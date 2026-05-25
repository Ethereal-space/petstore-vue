import api from './index'

export function getAccounts(filter = {}) {
  return api.get('/accounts', { params: filter })
}

export function getAccount(id) {
  return api.get(`/accounts/${id}`)
}

export function createAccount(data) {
  return api.post('/accounts', data)
}

export function updateAccount(id, data) {
  return api.put(`/accounts/${id}`, data)
}

export function deleteAccount(id) {
  return api.delete(`/accounts/${id}`)
}

export function resetPassword(id) {
  return api.put(`/accounts/${id}/password-reset`)
}
