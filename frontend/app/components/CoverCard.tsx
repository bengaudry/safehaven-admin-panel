import type { Cover } from "~/types/Cover";
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from "~/components/ui/dropdown-menu";
import { Button } from "~/components/ui/button";
import { Badge } from "~/components/ui/badge";
import { EllipsisVerticalIcon } from "lucide-react";
import { CoverService } from "~/services/CoverService";
import { useNavigate } from "react-router";

export function CoverCard({
  cover,
  productId,
}: {
  cover: Cover;
  productId: number;
}) {
  const navigate = useNavigate();

  const handleDeleteCover = async () => {
    try {
      if (
        confirm(`Are you sure you want to delete the cover '${cover.name}'?`)
      ) {
        await CoverService.deleteCover(cover.id);
        navigate(0);
      }
    } catch (error) {
      alert("Error occurred while deleting product");
    }
  };

  return (
    <li className="flex flex-row items-center gap-2 justify-between border border-neutral-300 rounded-lg pr-4">
      <div className="w-full h-full p-4 flex flex-row items-center justify-between gap-2">
        <div>
          <span className="font-medium text-lg">{cover.name}</span>
          <p className="text-neutral-500">
            {cover.description || "No description"}
          </p>
          <span>Limit : {cover.coverageLimit}€</span>
        </div>
        <Badge variant="outline">{cover.coverType}</Badge>
      </div>

      <DropdownMenu>
        <DropdownMenuTrigger asChild>
          <Button variant="outline">
            <EllipsisVerticalIcon />
          </Button>
        </DropdownMenuTrigger>
        <DropdownMenuContent>
          <DropdownMenuItem
            onClick={() =>
              navigate(`/products/${productId}/covers/${cover.id}/edit`)
            }
          >
            Edit
          </DropdownMenuItem>
          <DropdownMenuItem variant="destructive" onClick={handleDeleteCover}>
            Delete
          </DropdownMenuItem>
        </DropdownMenuContent>
      </DropdownMenu>
    </li>
  );
}
