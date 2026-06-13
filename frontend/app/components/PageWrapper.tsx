import type { PropsWithChildren, ReactNode } from "react";

export function PageWrapper({
  children,
  title,
  Before,
}: PropsWithChildren<{ title: string; Before?: ReactNode }>) {
  return (
    <div className="px-6 py-12">
      {Before}
      <h1 className="text-3xl font-bold mb-3">{title}</h1>
      {children}
    </div>
  );
}
