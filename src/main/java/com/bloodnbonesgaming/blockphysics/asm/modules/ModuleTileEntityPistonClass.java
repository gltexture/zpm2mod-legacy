package com.bloodnbonesgaming.blockphysics.asm.modules;

import com.bloodnbonesgaming.blockphysics.hlp.SrgMappings;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

import com.bloodnbonesgaming.blockphysics.hlp.BPASMHelper;
import squeek.asmhelper.com.bloodnbonesgaming.lib.ASMHelper;
import squeek.asmhelper.com.bloodnbonesgaming.lib.ObfHelper;

import com.bloodnbonesgaming.blockphysics.ModInfo;
import com.bloodnbonesgaming.blockphysics.asm.ASMPlugin;
import com.bloodnbonesgaming.lib.core.ASMAdditionRegistry;
import com.bloodnbonesgaming.lib.core.insn.RedirectedFieldInsnNode;
import com.bloodnbonesgaming.lib.core.insn.RedirectedMethodInsnNode;
import com.bloodnbonesgaming.lib.core.module.IClassTransformerModule;

public class ModuleTileEntityPistonClass implements IClassTransformerModule
{
	@Override
	public String[] getClassesToTransform()
	{
		return new String[]{
				"net.minecraft.tileentity.TileEntityPiston"
		};
	}

	@Override
	public String getModuleName()
	{
		return "transformTileEntityPistonClass";
	}

	@Override
	public boolean canBeDisabled()
	{
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		if (bytes == null || !"net.minecraft.tileentity.TileEntityPiston".equals(transformedName)) {
			return bytes;
		}

		ASMPlugin.log.info("Transforming class: " + transformedName);

		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);

		MethodNode methodNode = BPASMHelper.findMethodNodeOfClass(
				classNode,
				"<init>",
				"(Lnet/minecraft/block/Block;IIZZ)V"
		);
		if (methodNode != null) {
			this.transformInit(methodNode);
		} else {
			throw new RuntimeException("Could not find <init> method in " + transformedName);
		}

		methodNode = ModuleEntityTrackerClass.findMappedMethod(classNode, "func_145866_f", "()V");
		if (methodNode != null) {
			this.transformClearPistonTileEntity(methodNode);
		} else {
			throw new RuntimeException("Could not find clearPistonTileEntity method in " + transformedName);
		}

		methodNode = ModuleEntityTrackerClass.findMappedMethod(classNode, "func_145845_h", "()V");
		if (methodNode != null) {
			this.transformUpdateEntity(methodNode);
		} else {
			throw new RuntimeException("Could not find updateEntity method in " + transformedName);
		}

		methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_145839_a",
				"(Lnet/minecraft/nbt/NBTTagCompound;)V"
		);
		if (methodNode != null) {
			this.transformReadFromNBT(methodNode);
		} else {
			throw new RuntimeException("Could not find readFromNBT method in " + transformedName);
		}

		methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_145841_b",
				"(Lnet/minecraft/nbt/NBTTagCompound;)V"
		);
		if (methodNode != null) {
			this.transformWriteToNBT(methodNode);
		} else {
			throw new RuntimeException("Could not find writeToNBT method in " + transformedName);
		}

		return ASMHelper.writeClassToBytes(classNode);
	}

	public void transformInit(final MethodNode method)
	{
		final AbstractInsnNode target = ASMHelper.findLastInstructionWithOpcode(method, Opcodes.RETURN);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new InsnNode(Opcodes.ACONST_NULL));
		toInject.add(new RedirectedFieldInsnNode(Opcodes.PUTFIELD, "net/minecraft/tileentity/TileEntityPiston", "movingBlockTileEntityData", "Lnet/minecraft/nbt/NBTTagCompound;", this));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new InsnNode(Opcodes.ICONST_0));
		toInject.add(new RedirectedFieldInsnNode(Opcodes.PUTFIELD, "net/minecraft/tileentity/TileEntityPiston", "bpmeta", "I", this));

		method.instructions.insertBefore(target, toInject);
	}

	public void transformClearPistonTileEntity(final MethodNode method) {
		final String notifyBlockOfNeighborChangeName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/world/World",
				"func_147460_e",
				"(IIILnet/minecraft/block/Block;)V"
		);

		final AbstractInsnNode target = ASMHelper.find(
				method.instructions,
				new MethodInsnNode(
						Opcodes.INVOKEVIRTUAL,
						"net/minecraft/world/World",
						notifyBlockOfNeighborChangeName != null ? notifyBlockOfNeighborChangeName : "func_147460_e",
						"(IIILnet/minecraft/block/Block;)V",
						false
				)
		);

		final String tileEntityOwner = "net/minecraft/tileentity/TileEntity";

		final String worldObjName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145850_b"
		);
		final String xCoordName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145851_c"
		);
		final String yCoordName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145848_d"
		);
		final String zCoordName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145849_e"
		);
		final String storedBlockName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/tileentity/TileEntityPiston",
				"field_145869_a"
		);
		final String storedMetadataName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/tileentity/TileEntityPiston",
				"field_145876_i"
		);
		final String createTileEntityName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/block/Block",
				"func_149915_a",
				"(Lnet/minecraft/world/World;I)Lnet/minecraft/tileentity/TileEntity;"
		);
		final String readFromNBTName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/tileentity/TileEntity",
				"func_145839_a",
				"(Lnet/minecraft/nbt/NBTTagCompound;)V"
		);
		final String setTileEntityName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/world/World",
				"func_147455_a",
				"(IIILnet/minecraft/tileentity/TileEntity;)V"
		);

		final InsnList toInject = new InsnList();


		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				worldObjName != null ? worldObjName : "field_145850_b",
				"Lnet/minecraft/world/World;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				xCoordName != null ? xCoordName : "field_145851_c",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				yCoordName != null ? yCoordName : "field_145848_d",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				zCoordName != null ? zCoordName : "field_145849_e",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"bpmeta",
				"I",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKESTATIC,
				ModInfo.MAIN_PACKACE + "/blockphysics/BlockPhysics",
				"setBlockBPdata",
				"(Lnet/minecraft/world/World;IIII)Z",
				false,
				this
		));
		toInject.add(new InsnNode(Opcodes.POP));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));

		final LabelNode label1 = new LabelNode();
		toInject.add(new JumpInsnNode(Opcodes.IFNULL, label1));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				storedBlockName != null ? storedBlockName : "field_145869_a",
				"Lnet/minecraft/block/Block;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				worldObjName != null ? worldObjName : "field_145850_b",
				"Lnet/minecraft/world/World;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				storedMetadataName != null ? storedMetadataName : "field_145876_i",
				"I",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/block/Block",
				createTileEntityName != null ? createTileEntityName : "func_149915_a",
				"(Lnet/minecraft/world/World;I)Lnet/minecraft/tileentity/TileEntity;",
				false,
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ASTORE, 1));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/tileentity/TileEntity",
				readFromNBTName != null ? readFromNBTName : "func_145839_a",
				"(Lnet/minecraft/nbt/NBTTagCompound;)V",
				false,
				this
		));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				worldObjName != null ? worldObjName : "field_145850_b",
				"Lnet/minecraft/world/World;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				xCoordName != null ? xCoordName : "field_145851_c",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				yCoordName != null ? yCoordName : "field_145848_d",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				zCoordName != null ? zCoordName : "field_145849_e",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/world/World",
				setTileEntityName != null ? setTileEntityName : "func_147455_a",
				"(IIILnet/minecraft/tileentity/TileEntity;)V",
				false,
				this
		));
		toInject.add(label1);

		method.instructions.insert(target, toInject);
	}

	public void transformUpdateEntity(final MethodNode method) {
		final String notifyBlockOfNeighborChangeName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/world/World",
				"func_147460_e",
				"(IIILnet/minecraft/block/Block;)V"
		);

		final AbstractInsnNode target = ASMHelper.find(
				method.instructions,
				new MethodInsnNode(
						Opcodes.INVOKEVIRTUAL,
						"net/minecraft/world/World",
						notifyBlockOfNeighborChangeName != null ? notifyBlockOfNeighborChangeName : "func_147460_e",
						"(IIILnet/minecraft/block/Block;)V",
						false
				)
		);
		final String tileEntityOwner = "net/minecraft/tileentity/TileEntity";
		final String worldObjName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145850_b"
		);
		final String xCoordName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145851_c"
		);
		final String yCoordName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145848_d"
		);
		final String zCoordName = SrgMappings.getAlternativeFieldName(
				tileEntityOwner,
				"field_145849_e"
		);
		final String storedBlockName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/tileentity/TileEntityPiston",
				"field_145869_a"
		);
		final String storedMetadataName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/tileentity/TileEntityPiston",
				"field_145876_i"
		);
		final String createTileEntityName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/block/Block",
				"func_149915_a",
				"(Lnet/minecraft/world/World;I)Lnet/minecraft/tileentity/TileEntity;"
		);
		final String readFromNBTName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/tileentity/TileEntity",
				"func_145839_a",
				"(Lnet/minecraft/nbt/NBTTagCompound;)V"
		);
		final String setTileEntityName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/world/World",
				"func_147455_a",
				"(IIILnet/minecraft/tileentity/TileEntity;)V"
		);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				worldObjName != null ? worldObjName : "field_145850_b",
				"Lnet/minecraft/world/World;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				xCoordName != null ? xCoordName : "field_145851_c",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				yCoordName != null ? yCoordName : "field_145848_d",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				zCoordName != null ? zCoordName : "field_145849_e",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"bpmeta",
				"I",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKESTATIC,
				ModInfo.MAIN_PACKACE + "/blockphysics/BlockPhysics",
				"setBlockBPdata",
				"(Lnet/minecraft/world/World;IIII)Z",
				false,
				this
		));
		toInject.add(new InsnNode(Opcodes.POP));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));

		final LabelNode label1 = new LabelNode();
		toInject.add(new JumpInsnNode(Opcodes.IFNULL, label1));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				storedBlockName != null ? storedBlockName : "field_145869_a",
				"Lnet/minecraft/block/Block;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				worldObjName != null ? worldObjName : "field_145850_b",
				"Lnet/minecraft/world/World;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				storedMetadataName != null ? storedMetadataName : "field_145876_i",
				"I",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/block/Block",
				createTileEntityName != null ? createTileEntityName : "func_149915_a",
				"(Lnet/minecraft/world/World;I)Lnet/minecraft/tileentity/TileEntity;",
				false,
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ASTORE, 1));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/tileentity/TileEntity",
				readFromNBTName != null ? readFromNBTName : "func_145839_a",
				"(Lnet/minecraft/nbt/NBTTagCompound;)V",
				false,
				this
		));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				worldObjName != null ? worldObjName : "field_145850_b",
				"Lnet/minecraft/world/World;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				tileEntityOwner,
				xCoordName != null ? xCoordName : "field_145851_c",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				yCoordName != null ? yCoordName : "field_145848_d",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				zCoordName != null ? zCoordName : "field_145849_e",
				"I",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/world/World",
				setTileEntityName != null ? setTileEntityName : "func_147455_a",
				"(IIILnet/minecraft/tileentity/TileEntity;)V",
				false,
				this
		));
		toInject.add(label1);

		method.instructions.insert(target, toInject);
	}

	public void transformReadFromNBT(final MethodNode method) {
		final AbstractInsnNode target = ASMHelper.findLastInstructionWithOpcode(method, Opcodes.RETURN);

		final String hasKeyName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/nbt/NBTTagCompound",
				"func_74764_b",
				"(Ljava/lang/String;)Z"
		);

		final String getByteName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/nbt/NBTTagCompound",
				"func_74771_c",
				"(Ljava/lang/String;)B"
		);

		final String getCompoundTagName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/nbt/NBTTagCompound",
				"func_74775_l",
				"(Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;"
		);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new LdcInsnNode("BPData"));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/nbt/NBTTagCompound",
				hasKeyName != null ? hasKeyName : "func_74764_b",
				"(Ljava/lang/String;)Z",
				false,
				this
		));

		final LabelNode label1 = new LabelNode();
		toInject.add(new JumpInsnNode(Opcodes.IFEQ, label1));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new LdcInsnNode("BPData"));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/nbt/NBTTagCompound",
				getByteName != null ? getByteName : "func_74771_c",
				"(Ljava/lang/String;)B",
				false,
				this
		));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.PUTFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"bpmeta",
				"I",
				this
		));
		toInject.add(label1);

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new LdcInsnNode("TileEntityData"));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/nbt/NBTTagCompound",
				hasKeyName != null ? hasKeyName : "func_74764_b",
				"(Ljava/lang/String;)Z",
				false,
				this
		));

		final LabelNode label2 = new LabelNode();
		toInject.add(new JumpInsnNode(Opcodes.IFEQ, label2));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new LdcInsnNode("TileEntityData"));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/nbt/NBTTagCompound",
				getCompoundTagName != null ? getCompoundTagName : "func_74775_l",
				"(Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;",
				false,
				this
		));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.PUTFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));
		toInject.add(label2);

		method.instructions.insertBefore(target, toInject);
	}

	public void transformWriteToNBT(final MethodNode method) {
		final AbstractInsnNode target = ASMHelper.findLastInstructionWithOpcode(method, Opcodes.RETURN);

		final String setByteName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/nbt/NBTTagCompound",
				"func_74774_a",
				"(Ljava/lang/String;B)V"
		);

		final String setTagName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/nbt/NBTTagCompound",
				"func_74782_a",
				"(Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V"
		);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new LdcInsnNode("BPData"));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"bpmeta",
				"I",
				this
		));
		toInject.add(new InsnNode(Opcodes.I2B));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/nbt/NBTTagCompound",
				setByteName != null ? setByteName : "func_74774_a",
				"(Ljava/lang/String;B)V",
				false,
				this
		));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));

		final LabelNode label1 = new LabelNode();
		toInject.add(new JumpInsnNode(Opcodes.IFNULL, label1));

		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new LdcInsnNode("TileEntityData"));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/tileentity/TileEntityPiston",
				"movingBlockTileEntityData",
				"Lnet/minecraft/nbt/NBTTagCompound;",
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/nbt/NBTTagCompound",
				setTagName != null ? setTagName : "func_74782_a",
				"(Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V",
				false,
				this
		));
		toInject.add(label1);

		method.instructions.insertBefore(target, toInject);
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry registry) {
		registry.registerFieldAddition("net/minecraft/tileentity/TileEntityPiston", new FieldNode(Opcodes.ACC_PUBLIC, "movingBlockTileEntityData", "Lnet/minecraft/nbt/NBTTagCompound;", null, null));
		registry.registerFieldAddition("net/minecraft/tileentity/TileEntityPiston", new FieldNode(Opcodes.ACC_PUBLIC, "bpmeta", "I", null, null));
	}
}