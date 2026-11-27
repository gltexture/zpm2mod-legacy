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

public class ModuleBlockFarmlandClass implements IClassTransformerModule
{
	@Override
	public String[] getClassesToTransform()
	{
		return new String[]{
				"net.minecraft.block.BlockFarmland"
		};
	}

	@Override
	public String getModuleName()
	{
		return "transformBlockFarmlandClass";
	}

	@Override
	public boolean canBeDisabled()
	{
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		if (bytes == null || !"net.minecraft.block.BlockFarmland".equals(transformedName)) {
			return bytes;
		}

		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);

		ASMPlugin.log.info("Transforming class: " + transformedName);

		// onFallenUpon
		final MethodNode methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_149746_a",
				"(Lnet/minecraft/world/World;IIILnet/minecraft/entity/Entity;F)V"
		);

		if (methodNode != null) {
			this.transformOnFallenUpon(methodNode);
		} else {
			throw new RuntimeException("Could not find onFallenUpon method in " + transformedName);
		}

		return ASMHelper.writeClassToBytes(classNode);
	}

	public void transformOnFallenUpon(final MethodNode method) {
		final AbstractInsnNode target = ASMHelper.findFirstInstructionWithOpcode(
				method,
				Opcodes.RETURN
		);

		if (target == null) {
			throw new RuntimeException("Unexpected instruction pattern in BlockFarmland.onFallenUpon");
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

		method.instructions.insertBefore(target, this.createOnFallenUponInsnList(
				blockRegistryName,
				getNameForObjectName
		));

		final AbstractInsnNode target2 = ASMHelper.findLastInstructionWithOpcode(
				method,
				Opcodes.RETURN
		);

		if (target2 == null) {
			throw new RuntimeException("Unexpected instruction pattern in BlockFarmland.onFallenUpon");
		}

		method.instructions.insertBefore(target2, this.createOnFallenUponInsnList(
				blockRegistryName,
				getNameForObjectName
		));
	}

	private InsnList createOnFallenUponInsnList(
			final String blockRegistryName,
			final String getNameForObjectName
	) {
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

		return toInject;
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry arg0) {}
}