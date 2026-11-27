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

import com.bloodnbonesgaming.blockphysics.asm.ASMPlugin;
import com.bloodnbonesgaming.lib.core.ASMAdditionRegistry;
import com.bloodnbonesgaming.lib.core.insn.RedirectedMethodInsnNode;
import com.bloodnbonesgaming.lib.core.module.IClassTransformerModule;

public class ModuleBlockChestClass implements IClassTransformerModule
{
	@Override
	public String[] getClassesToTransform()
	{
		return new String[]{
				"net.minecraft.block.BlockChest"
		};
	}

	@Override
	public String getModuleName()
	{
		return "transformBlockChestClass";
	}

	@Override
	public boolean canBeDisabled()
	{
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		if (bytes == null || !"net.minecraft.block.BlockChest".equals(transformedName)) {
			return bytes;
		}

		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);

		ASMPlugin.log.info("Transforming class: " + transformedName);

		// onBlockAdded
		final MethodNode methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_149726_b",
				"(Lnet/minecraft/world/World;III)V"
		);

		if (methodNode != null) {
			this.transformOnBlockAdded(methodNode);
		} else {
			throw new RuntimeException("Could not find onBlockAdded method in " + transformedName);
		}

		return ASMHelper.writeClassToBytes(classNode);
	}

	public void transformOnBlockAdded(final MethodNode method) {
		final String owner = "net/minecraft/block/BlockChest";
		final String srgName = "func_149954_e";
		final String desc = "(Lnet/minecraft/world/World;III)V";

		String methodName = SrgMappings.getAlternativeMethodName(
				owner,
				srgName,
				desc
		);

		if (methodName == null) {
			methodName = srgName;
		}

		final InsnList toFind = new InsnList();

		toFind.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toFind.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toFind.add(new VarInsnNode(Opcodes.ILOAD, 2));
		toFind.add(new VarInsnNode(Opcodes.ILOAD, 3));
		toFind.add(new VarInsnNode(Opcodes.ILOAD, 4));

		toFind.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				owner,
				methodName,
				desc,
				false,
				this
		));

		final AbstractInsnNode start = ASMHelper.find(
				method.instructions,
				toFind
		);

		if (start == null) {
			throw new RuntimeException(
					"Unexpected instruction pattern in BlockChest.onBlockAdded"
			);
		}

		final AbstractInsnNode end = ASMHelper.move(start, 6);

		if (end == null) {
			throw new RuntimeException(
					"Could not find end of instruction pattern in BlockChest.onBlockAdded"
			);
		}

		ASMHelper.removeFromInsnListUntil(method.instructions, start, end);
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry arg0) {}
}