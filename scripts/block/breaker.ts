import { BlockBaseComponent, NeighborUpdateEvent } from "@lpsmods/mc-utils";
import { BlockComponentTickEvent, CustomComponentParameters } from "@minecraft/server";
import { makeId } from "scripts/utils";
const EXCLUDE = ["minecraft:bedrock"];

export interface BreakerBlockComponentOptions {}

export class BreakerBlockComponent extends BlockBaseComponent {
  static typeId = makeId("breaker");

  constructor() {
    super();
    this.onTick = this.onTick.bind(this);
  }

  breakBlock(event: BlockComponentTickEvent, dir: string): void {
    var o;
    switch (dir) {
      case "up":
        o = event.block.below();
        break;
      case "down":
        o = event.block.above();
        break;
      case "north":
        o = event.block.south();
        break;
      case "south":
        o = event.block.north();
        break;
      case "east":
        o = event.block.west();
        break;
      case "west":
        o = event.block.east();
        break;
      default:
        return;
    }

    if (!o) return;
    const { x, y, z } = o.location;
    if (o.isAir || o.isLiquid || EXCLUDE.includes(o.typeId)) {
      event.dimension.runCommand(`setblock ${x} ${y} ${z} air destroy`);
    }
  }

  // EVENTS

  onNeighborUpdate(event: NeighborUpdateEvent, args: CustomComponentParameters): void {
    const dir = event.block.permutation.getState("minecraft:facing_direction") as string;
    this.breakBlock(event, dir);
  }

  onTick(event: BlockComponentTickEvent, args: CustomComponentParameters): void {
    this.neighborTick(event, args);
  }
}
