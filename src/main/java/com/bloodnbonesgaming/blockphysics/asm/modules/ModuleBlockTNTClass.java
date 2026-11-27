package com.bloodnbonesgaming.blockphysics.asm.modules;

import com.bloodnbonesgaming.blockphysics.hlp.SrgMappings;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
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

public class ModuleBlockTNTClass implements IClassTransformerModule
{
	@Override
	public String[] getClassesToTransform()
	{
		return new String[]{
				"net.minecraft.block.BlockTNT"
		};
	}

	@Override
	public String getModuleName()
	{
		return "transformBlockTNTClass";
	}

	@Override
	public boolean canBeDisabled()
	{
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		if (bytes == null || !"net.minecraft.block.BlockTNT".equals(transformedName)) {
			return bytes;
		}

		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);

		ASMPlugin.log.info("Transforming class: " + transformedName);

		// "onNeighborBlockChange", "(Lnet/minecraft/world/World;IIILnet/minecraft/block/Block;)V"
		MethodNode methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_149695_a",
				"(Lnet/minecraft/world/World;IIILnet/minecraft/block/Block;)V"
		);

		if (methodNode != null) {
			this.transformOnNeighborBlockChange(methodNode);
		} else {
			throw new RuntimeException("Could not find onNeighborBlockChange method in " + transformedName);
		}

		// "onBlockDestroyedByPlayer", "(Lnet/minecraft/world/World;IIII)V"
		methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_149664_b",
				"(Lnet/minecraft/world/World;IIII)V"
		);

		if (methodNode != null) {
			this.transformOnBlockDestroyedByPlayer(methodNode);
		} else {
			throw new RuntimeException("Could not find onBlockDestroyedByPlayer method in " + transformedName);
		}

		return ASMHelper.writeClassToBytes(classNode);
	}

	public void transformOnNeighborBlockChange(final MethodNode method) {
		// BlockPhysics.onNeighborBlockChange(
		//     p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_,
		//     Block.blockRegistry.getNameForObject(this)
		// );

		final AbstractInsnNode target = ASMHelper.findLastInstructionWithOpcode(method, Opcodes.RETURN);

		if (target == null) {
			throw new RuntimeException("Unexpected instruction pattern in BlockTNT.onNeighborBlockChange");
		}

		final String blockRegistryName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/block/Block",
				"field_149771_c"
		);

		final String getNameForObjectName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/util/RegistryNamespaced",
				"func_148750_c",
				"(Ljava/lang/Object;)Ljava/lang/String;"
		);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 2));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 3));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 4));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETSTATIC,
				"net/minecraft/block/Block",
				blockRegistryName != null ? blockRegistryName : "field_149771_c",
				"Lnet/minecraft/util/RegistryNamespaced;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/util/RegistryNamespaced",
				getNameForObjectName != null ? getNameForObjectName : "func_148750_c",
				"(Ljava/lang/Object;)Ljava/lang/String;",
				false,
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKESTATIC,
				ModInfo.MAIN_PACKACE + "/blockphysics/BlockPhysics",
				"onNeighborBlockChange",
				"(Lnet/minecraft/world/World;IIILjava/lang/String;)V",
				false,
				this
		));

		method.instructions.insertBefore(target, toInject);
	}

	public void transformOnBlockDestroyedByPlayer(final MethodNode method) {
		// BlockPhysics.onBlockDestroyedByPlayer(
		//     p_149664_1_, p_149664_2_, p_149664_3_, p_149664_4_, p_149664_5_,
		//     Block.blockRegistry.getNameForObject(this)
		// );

		final AbstractInsnNode target = ASMHelper.findLastInstructionWithOpcode(method, Opcodes.RETURN);

		if (target == null) {
			throw new RuntimeException("Unexpected instruction pattern in BlockTNT.onBlockDestroyedByPlayer");
		}

		final String blockRegistryName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/block/Block",
				"field_149771_c"
		);

		final String getNameForObjectName = SrgMappings.getAlternativeMethodName(
				"net/minecraft/util/RegistryNamespaced",
				"func_148750_c",
				"(Ljava/lang/Object;)Ljava/lang/String;"
		);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 2));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 3));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 4));
		toInject.add(new VarInsnNode(Opcodes.ILOAD, 5));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETSTATIC,
				"net/minecraft/block/Block",
				blockRegistryName != null ? blockRegistryName : "field_149771_c",
				"Lnet/minecraft/util/RegistryNamespaced;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/util/RegistryNamespaced",
				getNameForObjectName != null ? getNameForObjectName : "func_148750_c",
				"(Ljava/lang/Object;)Ljava/lang/String;",
				false,
				this
		));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKESTATIC,
				ModInfo.MAIN_PACKACE + "/blockphysics/BlockPhysics",
				"onBlockDestroyedByPlayer",
				"(Lnet/minecraft/world/World;IIIILjava/lang/String;)V",
				false,
				this
		));

		method.instructions.insertBefore(target, toInject);
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry arg0) {}
}