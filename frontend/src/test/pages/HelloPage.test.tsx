import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { render, screen } from '@testing-library/react'
import { afterEach, expect, test, vi } from 'vitest'
import { HelloPage } from '../../pages/HelloPage'

function renderPage() {
  const client = new QueryClient({ defaultOptions: { queries: { retry: false } } })
  render(
    <QueryClientProvider client={client}>
      <HelloPage />
    </QueryClientProvider>,
  )
}

afterEach(() => {
  vi.unstubAllGlobals()
})

test('shows the message from the API', async () => {
  const fetchMock = vi.fn(async () => Response.json({ message: 'Hello!', databaseTime: '2026-12-20T15:00:00Z' }))
  vi.stubGlobal('fetch', fetchMock)
  renderPage()
  expect(await screen.findByText('Hello!')).toBeInTheDocument()
  // Vitest always uses / as the base path, so there's no /kalabalik here
  expect(fetchMock).toHaveBeenCalledWith('/api/hello')
})

test('says so when the API is down', async () => {
  vi.stubGlobal('fetch', vi.fn(async () => new Response(null, { status: 500 })))
  renderPage()
  expect(await screen.findByRole('alert')).toHaveTextContent("didn't answer")
})
