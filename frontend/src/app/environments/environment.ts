// Local development environment configuration.
// Angular swaps this file with environment.prod.ts only during `ng build --configuration production`
// (configured under configurations.production.fileReplacements in angular.json).
export const environment = {
  production: false,
  // Points every Angular service to our local Spring Boot 3 backend.
  baseURL: 'http://localhost:8080/api/v1'
};
