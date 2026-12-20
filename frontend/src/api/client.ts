import { API_ROOT } from '../app/config'

export async function apiGet<T>(path: string): Promise<T> {
  const res = await fetch(`${API_ROOT}${path}`)
  if (!res.ok) {
    throw new Error(`Request failed (${res.status})`)
  }
  return (await res.json()) as T
}
