package io.github.afamiliarquiet.be_a_doll.letters;

import io.github.afamiliarquiet.be_a_doll.BeADoll;
import io.github.afamiliarquiet.be_a_doll.diary.BeALibrarian;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public record C2SKeysmashConfigSyncLetter(boolean useKeysmashing, boolean readableSelf, boolean readableOthers, String letterPoolOverride, float restockThreshold, boolean useOrderedSpooling, float baseClarityChance, float startingClarityScore, float keysmashedMultiplier, float spokenLoudlyClarity, float nonletterClarity) implements FabricPacket {
	public static final Identifier ID = BeADoll.id("keysmash_config_letter");
	public static final PacketType<C2SKeysmashConfigSyncLetter> TYPE = PacketType.create(ID, C2SKeysmashConfigSyncLetter::create);

	// this certainly isn't super ideal
	public static final C2SKeysmashConfigSyncLetter DEFAULT = new C2SKeysmashConfigSyncLetter(true, false, true, "", 0.13f, false, 0.31f, 1f, 0.8f, 1.3f, 1f);

	private static C2SKeysmashConfigSyncLetter create(PacketByteBuf packetByteBuf) {
		return new C2SKeysmashConfigSyncLetter(
			packetByteBuf.readBoolean(),
			packetByteBuf.readBoolean(),
			packetByteBuf.readBoolean(),
			packetByteBuf.readString(),
			packetByteBuf.readFloat(),
			packetByteBuf.readBoolean(),
			packetByteBuf.readFloat(),
			packetByteBuf.readFloat(),
			packetByteBuf.readFloat(),
			packetByteBuf.readFloat(),
			packetByteBuf.readFloat()
		);
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
		packetByteBuf.writeBoolean(useKeysmashing);
		packetByteBuf.writeBoolean(readableSelf);
		packetByteBuf.writeString(letterPoolOverride);
		packetByteBuf.writeFloat(restockThreshold);
		packetByteBuf.writeBoolean(useOrderedSpooling);
		packetByteBuf.writeFloat(baseClarityChance);
		packetByteBuf.writeFloat(startingClarityScore);
		packetByteBuf.writeFloat(keysmashedMultiplier);
		packetByteBuf.writeFloat(spokenLoudlyClarity);
		packetByteBuf.writeFloat(nonletterClarity);
	}

	@Override
	public PacketType<?> getType() {
		return TYPE;
	}

	public static void receive(C2SKeysmashConfigSyncLetter letter, ServerPlayerEntity player, PacketSender sender) {
		BeALibrarian.filePasswordManager(player, letter);
	}
}
