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

public class ModuleNetHandlerPlayClientClass implements IClassTransformerModule
{
	@Override
	public String[] getClassesToTransform()
	{
		return new String[]{
				"net.minecraft.client.network.NetHandlerPlayClient"
		};
	}

	@Override
	public String getModuleName()
	{
		return "transformNetHandlerPlayClientClass";
	}

	@Override
	public boolean canBeDisabled()
	{
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		if (bytes == null || !"net.minecraft.client.network.NetHandlerPlayClient".equals(transformedName)) {
			return bytes;
		}

		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);

		ASMPlugin.log.info("Transforming class: " + transformedName);

		// "handleSpawnObject", "(Lnet/minecraft/network/play/server/S0EPacketSpawnObject;)V"
		final MethodNode methodNode = ModuleEntityTrackerClass.findMappedMethod(
				classNode,
				"func_147235_a",
				"(Lnet/minecraft/network/play/server/S0EPacketSpawnObject;)V"
		);

		if (methodNode != null) {
			this.transformHandleSpawnObject(methodNode);
		} else {
			throw new RuntimeException("Could not find handleSpawnObject method in " + transformedName);
		}

		return ASMHelper.writeClassToBytesNoDeobfSkipFrames(classNode);
	}

	public void transformHandleSpawnObject(final MethodNode method) {
		final AbstractInsnNode target = ASMHelper.find(
				method.instructions,
				new TypeInsnNode(Opcodes.NEW, "net/minecraft/entity/item/EntityFallingBlock")
		);

		if (target == null) {
			throw new RuntimeException("Unexpected instruction pattern in NetHandlerPlayClient.handleSpawnObject");
		}

		// object = BlockPhysics.createFallingsand(this.clientWorldController, d0, d1, d2, p_147235_1_);
		// p_147235_1_.func_149002_g(1);

		final String clientWorldControllerName = SrgMappings.getAlternativeFieldName(
				"net/minecraft/client/network/NetHandlerPlayClient",
				"field_147300_g"
		);

		final InsnList toInject = new InsnList();
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 0));
		toInject.add(new RedirectedFieldInsnNode(
				Opcodes.GETFIELD,
				"net/minecraft/client/network/NetHandlerPlayClient",
				clientWorldControllerName != null ? clientWorldControllerName : "field_147300_g",
				"Lnet/minecraft/client/multiplayer/WorldClient;",
				this
		));
		toInject.add(new VarInsnNode(Opcodes.DLOAD, 2));
		toInject.add(new VarInsnNode(Opcodes.DLOAD, 4));
		toInject.add(new VarInsnNode(Opcodes.DLOAD, 6));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKESTATIC,
				ModInfo.MAIN_PACKACE + "/blockphysics/BlockPhysics",
				"createFallingsand",
				"(Lnet/minecraft/world/World;DDDLnet/minecraft/network/play/server/S0EPacketSpawnObject;)Lnet/minecraft/entity/item/EntityFallingBlock;",
				false,
				this
		));
		toInject.add(new VarInsnNode(Opcodes.ASTORE, 8));
		toInject.add(new VarInsnNode(Opcodes.ALOAD, 1));
		toInject.add(new InsnNode(Opcodes.ICONST_1));
		toInject.add(new RedirectedMethodInsnNode(
				Opcodes.INVOKEVIRTUAL,
				"net/minecraft/network/play/server/S0EPacketSpawnObject",
				"func_149002_g",
				"(I)V",
				false,
				this
		));

		method.instructions.insertBefore(target, toInject);

		// Remove the calls we just replaced.
		final AbstractInsnNode start = ASMHelper.find(
				method.instructions,
				new TypeInsnNode(Opcodes.NEW, "net/minecraft/entity/item/EntityFallingBlock")
		);

		if (start == null) {
			throw new RuntimeException("Could not find EntityFallingBlock NEW instruction after injection");
		}

		final AbstractInsnNode end = ASMHelper.move(start, 23);

		if (end == null) {
			throw new RuntimeException("Could not find end of replaced instruction sequence in NetHandlerPlayClient.handleSpawnObject");
		}

		ASMHelper.removeFromInsnListUntil(method.instructions, start, end);
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry arg0) {}
}