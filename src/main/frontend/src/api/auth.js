import api from './index'

export function login(username, password) {
  return api.post('/auth/login', { username, password })
}

export function register(admin) {
  return api.post('/auth/register', admin)
}

export function logout() {
  return api.post('/auth/logout')
}
