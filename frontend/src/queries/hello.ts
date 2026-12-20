import { useQuery } from '@tanstack/react-query'
import { fetchHello } from '../api/hello'

export const useHello = () => useQuery({ queryKey: ['hello'], queryFn: fetchHello })
