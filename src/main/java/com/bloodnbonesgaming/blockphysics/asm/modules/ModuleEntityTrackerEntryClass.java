package com.bloodnbonesgaming.blockphysics.asm.modules;

import com.bloodnbonesgaming.blockphysics.hlp.SrgMappings;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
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

public class ModuleEntityTrackerEntryClass implements IClassTransformerModule
{
	@Override
	public String[] getClassesToTransform()
	{
		return new String[]{
				"net.minecraft.entity.EntityTrackerEntry"
		};
	}

	@Override
	public String getModuleName()
	{
		return "transformEntityTrackerEntryClass";
	}

	@Override
	public boolean canBeDisabled()
	{
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes)
	{
		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);

		if (transformedName.equals("net.minecraft.entity.EntityTrackerEntry"))
		{
			ASMPlugin.log.info("Transforming class: " + transformedName);

			//"func_151260_c", "()Lnet/minecraft/network/Packet;"
			final MethodNode methodNode = BPASMHelper.findMethodNodeOfClass(classNode, "func_151260_c", "()Lnet/minecraft/network/Packet;");
			if (methodNode != null)
			{
				this.transformFunc_151260_c(methodNode);
			} else {
				throw new RuntimeException("Could not find func_151260_c method in " + transformedName);
			}

			return ASMHelper.writeClassToBytesNoDeobfSkipFrames(classNode);
		}
		return bytes;
	}

	public void transformFunc_151260_c(final MethodNode method)
	{
		//Remove old return
		final AbstractInsnNode target = ASMHelper.find(method.instructions, new TypeInsnNode(Opcodes.INSTANCEOF, "net/minecraft/entity/item/EntityFallingBlock"));
		final AbstractInsnNode start = ASMHelper.move(target, 2);
		final AbstractInsnNode end = ASMHelper.move(start, 23);
		final AbstractInsnNode target2 = ASMHelper.move(target, 1);

		ASMHelper.removeFromInsnListUntil(method.instructions, start, end);

		//return BlockPhysics.spawnFallingSandPacket((EntityFallingBlock)this.myEntity);
		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		final String owner = "net/minecraft/entity/EntityTrackerEntry";
		final String srgName = "field_73132_a";

		String fieldName = SrgMappings.getAlternativeFieldName(owner, srgName);

		if (fieldName == null) {
			fieldName = srgName;
		}

		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				owner,
				fieldName,
				"Lnet/minecraft/entity/Entity;",
				this
		));		toInject.add(new TypeInsnNode(Opcodes.CHECKCAST, "net/minecraft/entity/item/EntityFallingBlock"));
		toInject.add(new RedirectedMethodInsnNode(Opcodes.INVOKESTATIC, ModInfo.MAIN_PACKACE + "/blockphysics/BlockPhysics", "spawnFallingSandPacket", "(Lnet/minecraft/entity/item/EntityFallingBlock;)Lnet/minecraft/network/play/server/S0EPacketSpawnObject;", false, this));
		toInject.add(new InsnNode(Opcodes.ARETURN));

		method.instructions.insert(target2, toInject);

		//BlockPhysics.printMethod(method);
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry arg0) {}
}