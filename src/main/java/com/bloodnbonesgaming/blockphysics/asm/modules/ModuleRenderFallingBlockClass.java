
package com.bloodnbonesgaming.blockphysics.asm.modules;

import com.bloodnbonesgaming.blockphysics.ModInfo;
import com.bloodnbonesgaming.blockphysics.asm.ASMPlugin;
import com.bloodnbonesgaming.blockphysics.hlp.BPASMHelper;
import com.bloodnbonesgaming.blockphysics.hlp.SrgMappings;
import com.bloodnbonesgaming.lib.core.ASMAdditionRegistry;
import com.bloodnbonesgaming.lib.core.insn.RedirectedMethodInsnNode;
import com.bloodnbonesgaming.lib.core.module.IClassTransformerModule;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import squeek.asmhelper.com.bloodnbonesgaming.lib.ASMHelper;

public class ModuleRenderFallingBlockClass implements IClassTransformerModule {
	private static final String TARGET_CLASS = "net.minecraft.client.renderer.entity.RenderFallingBlock";
	private static final String ENTITY_DESC = "(Lnet/minecraft/entity/item/EntityFallingBlock;DDDFF)V";
	private static final String RENDER_BLOCKS = "net/minecraft/client/renderer/RenderBlocks";
	private static final String RENDER_BLOCK_DESC = "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;IIII)V";
	private static final String BCLIENT = ModInfo.MAIN_PACKACE + "/blockphysics/BClient";

	@Override
	public String[] getClassesToTransform() {
		return new String[]{TARGET_CLASS};
	}

	@Override
	public String getModuleName() {
		return "transformRenderFallingBlockClass";
	}

	@Override
	public boolean canBeDisabled() {
		return false;
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		if (bytes == null || !TARGET_CLASS.equals(transformedName)) {
			return bytes;
		}

		ASMPlugin.log.info("Transforming class: " + transformedName);

		final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);
		final MethodNode method = BPASMHelper.findMethodNodeOfClass(classNode, "func_76986_a", ENTITY_DESC);

		if (method == null) {
			throw new RuntimeException("Could not find RenderFallingBlock.doRender: " + ENTITY_DESC);
		}

		transformDoRender(method);
		return ASMHelper.writeClassToBytes(classNode);
	}

	public void transformDoRender(final MethodNode method) {
		final AbstractInsnNode firstInstruction = ASMHelper.findFirstInstruction(method);

		if (firstInstruction == null) {
			throw new RuntimeException("Could not find first instruction in RenderFallingBlock.doRender");
		}

		final InsnList cancelRender = new InsnList();
		cancelRender.add(new VarInsnNode(Opcodes.ALOAD, 1));
		cancelRender.add(new RedirectedMethodInsnNode(Opcodes.INVOKESTATIC, BCLIENT, "cancelRender", "(Lnet/minecraft/entity/item/EntityFallingBlock;)Z", false, this));

		final LabelNode continueRender = new LabelNode();
		cancelRender.add(new JumpInsnNode(Opcodes.IFEQ, continueRender));
		cancelRender.add(new InsnNode(Opcodes.RETURN));
		cancelRender.add(continueRender);

		method.instructions.insertBefore(firstInstruction, cancelRender);

		final AbstractInsnNode target2 = ASMHelper.find(method.instructions, new VarInsnNode(Opcodes.ISTORE, 14));

		if (target2 == null) {
			throw new RuntimeException("Could not find ISTORE 14 in RenderFallingBlock.doRender");
		}

		final AbstractInsnNode start = ASMHelper.move(target2, 1);

		if (start == null) {
			throw new RuntimeException("Could not find start of block-check sequence");
		}

		final AbstractInsnNode end = ASMHelper.move(start, 9);

		if (end == null) {
			throw new RuntimeException("Could not find end of block-check sequence");
		}

		final String srgName = "func_147749_a";
		String methodName = SrgMappings.getAlternativeMethodName(RENDER_BLOCKS, srgName, RENDER_BLOCK_DESC);

		if (methodName == null) {
			methodName = srgName;
		}

		final AbstractInsnNode instruction = ASMHelper.find(method.instructions, new MethodInsnNode(Opcodes.INVOKEVIRTUAL, RENDER_BLOCKS, methodName, RENDER_BLOCK_DESC, false));

		if (instruction == null) {
			throw new RuntimeException("Could not find RenderBlocks." + methodName + RENDER_BLOCK_DESC + " in RenderFallingBlock.doRender");
		}

		final AbstractInsnNode replacement = new RedirectedMethodInsnNode(Opcodes.INVOKESTATIC, BCLIENT, "renderBlockSandFalling", "(Lnet/minecraft/client/renderer/RenderBlocks;Lnet/minecraft/block/Block;Lnet/minecraft/world/World;IIII)V", false, this);

		method.instructions.set(instruction, replacement);
		ASMPlugin.log.info("Successfully transformed RenderFallingBlock.doRender");
	}

	@Override
	public void registerAdditions(final ASMAdditionRegistry registry) {
	}
}
