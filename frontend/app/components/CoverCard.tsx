import type {Cover} from "~/types/Cover";
import {DropdownMenu, DropdownMenuContent, DropdownMenuItem, DropdownMenuTrigger} from "~/components/ui/dropdown-menu";
import {NavLink} from "react-router";
import {Button} from "~/components/ui/button";
import {EllipsisVerticalIcon} from "lucide-react";

export function CoverCard({cover}: { cover: Cover }) {
    return <li
        className="flex flex-row items-center gap-2 justify-between border border-neutral-300 rounded-lg pr-4">
        <NavLink to={`/covers/${cover.id}`}
                 className="w-full h-full p-4 flex flex-row items-center justify-between gap-2 hover:bg-neutral-100 transition-colors">
            <div>
                <span className="font-medium text-lg">{cover.name}</span>
                <p className="text-neutral-500">{cover.description || "No description"}</p>
                <span>Limit : {cover.coverageLimit}€</span>
            </div>
            <span className="text-neutral-500">{cover.coverType}</span>
        </NavLink>

        <DropdownMenu>
            <DropdownMenuTrigger asChild>
                <Button variant="outline"><EllipsisVerticalIcon/></Button>
            </DropdownMenuTrigger>
            <DropdownMenuContent>
                <DropdownMenuItem>Edit</DropdownMenuItem>
                <DropdownMenuItem variant="destructive">Delete</DropdownMenuItem>
            </DropdownMenuContent>
        </DropdownMenu>
    </li>
}