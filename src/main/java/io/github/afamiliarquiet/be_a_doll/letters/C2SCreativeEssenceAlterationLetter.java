package io.github.afamiliarquiet.be_a_doll.letters;

import io.github.afamiliarquiet.be_a_doll.BeADoll;
import io.github.afamiliarquiet.be_a_doll.BeASelf;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

// me sowing: haha fsdf;lkj yeah!!! thanks creative inventory screen now i know how to do an evil and strange slot!!
// me reaping: well this fdj;lksing sucks. why are you being evil to me too.
public record C2SCreativeEssenceAlterationLetter(boolean inserting, ItemStack statedCursorStack) implements FabricPacket {
	public static final Identifier ID = BeADoll.id("creative_essence_alteration_letter");
	public static final PacketType<C2SCreativeEssenceAlterationLetter> TYPE = PacketType.create(ID, C2SCreativeEssenceAlterationLetter::create);

	private static C2SCreativeEssenceAlterationLetter create(PacketByteBuf packetByteBuf) {
		return new C2SCreativeEssenceAlterationLetter(packetByteBuf.readBoolean(), packetByteBuf.readItemStack());
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
		packetByteBuf.writeBoolean(inserting);
		packetByteBuf.writeItemStack(statedCursorStack);
	}

	@Override
	public PacketType<?> getType() {
		return TYPE;
	}

	public static void receive(C2SCreativeEssenceAlterationLetter letter, ServerPlayerEntity player, PacketSender sender) {
		if (!player.isCreative()) {
			return; // how dare you. this is for creative only
		}
		// fire this off still for the tf effects n such to happen on server
		BeASelf.clickSelf(letter.statedCursorStack(), player, letter.inserting());
	}
}
