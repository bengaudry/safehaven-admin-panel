import type { PropsWithChildren } from "react";

export function PageLayout({ children }: PropsWithChildren) {
  return (
    <div>
      <main className="max-w-lg mx-auto">{children}</main>
    </div>
  );
}
