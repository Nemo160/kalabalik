import { useHello } from '../queries/hello'

export function HelloPage() {
  const { data, isPending, isError } = useHello()

  return (
    <main>
      <h1>Kalabalik</h1>
      {isPending && <p>Asking the server…</p>}
      {isError && <p role="alert">The server didn't answer. Is the backend running?</p>}
      {data && (
        <>
          <p>{data.message}</p>
          <p>The database says it's {new Date(data.databaseTime).toLocaleTimeString()}.</p>
        </>
      )}
    </main>
  )
}
