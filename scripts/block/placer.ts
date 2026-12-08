import { BlockBaseComponent, NeighborUpdateEvent } from "@lpsmods/mc-utils";
import { BlockComponentTickEvent, CustomComponentParameters } from "@minecraft/server";
import { makeId } from "scripts/utils";

export interface PlacerBlockComponentOptions {}

export class PlacerBlockComponent extends BlockBaseComponent {
  static typeId = makeId("placer");

  constructor() {
    super();
    this.onTick = this.onTick.bind(this);
  }

  // EVENTS

  onNeighborUpdate(event: NeighborUpdateEvent, args: CustomComponentParameters): void {}

  onTick(event: BlockComponentTickEvent, args: CustomComponentParameters): void {
    this.neighborTick(event, args);
  }
}
