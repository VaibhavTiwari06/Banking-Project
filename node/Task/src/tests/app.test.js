const request = require('supertest');

const app = require('../index');

describe('Task API app', () => {
    test('exports an Express app instance', () => {
        expect(app).toBeDefined();
        expect(typeof app).toBe('function');
    });

    test('GET /users/me without auth returns 401', async () => {
        const response = await request(app).get('/users/me');

        expect(response.status).toBe(401);
    });
});