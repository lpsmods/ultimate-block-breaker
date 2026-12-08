import { BlockComponentRegistry, ItemComponentRegistry } from "@minecraft/server";
import { BreakerBlockComponent } from "./block/breaker.js";
import { PlacerBlockComponent } from "./block/placer.js";
import { GuideBookComponent } from "@lpsmods/mc-utils";
import { pages } from "./guide/main.js";
import { makeId } from "./utils.js";

export function registerBlockComponents(reg: BlockComponentRegistry): void {
  reg.registerCustomComponent(BreakerBlockComponent.typeId, new BreakerBlockComponent());
  reg.registerCustomComponent(PlacerBlockComponent.typeId, new PlacerBlockComponent());
}

export function registerItemComponents(reg: ItemComponentRegistry): void {
  const id = makeId("guide_book");
  reg.registerCustomComponent(id, new GuideBookComponent(pages));
  GuideBookComponent.setup(id);
}
