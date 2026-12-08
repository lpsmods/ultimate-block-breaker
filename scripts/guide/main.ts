import { Icon, Pages } from "@lpsmods/mc-common";
import { changelog } from "#changelog";
import { blocks } from "./blocks";
import { items } from "./items";

export const pages: Pages = {
  home: {
    title: "#title",
    body: "#desc",
    buttons: ["blocks", "items", "creator"],
  },
  creator: {
    title: "#creator",
    icon: Icon.Comment,
    body: "#creator.desc",
  },
  ...blocks,
  ...items,
  ...changelog,
};
