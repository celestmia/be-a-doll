package io.github.afamiliarquiet.be_a_doll.letters;

import io.github.afamiliarquiet.be_a_doll.BeADoll;
import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

// i'll move this into its own file if i make any more. but i don't think i will
public record S2CDollDismountLetter(IntList dismountingDollIds) implements FabricPacket {
	public static final Identifier ID = BeADoll.id("doll_dismount_letter");
	public static final PacketType<S2CDollDismountLetter> TYPE = PacketType.create(ID, S2CDollDismountLetter::create);

	private static S2CDollDismountLetter create(PacketByteBuf packetByteBuf) {
		return new S2CDollDismountLetter(packetByteBuf.readIntList());
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
		packetByteBuf.writeIntList(dismountingDollIds);
	}

	@Override
	public PacketType<?> getType() {
		return TYPE;
	}
}
