# EventMaster API

Backend Laravel 12 para la Tarea 4 de EventMaster.

## Ejecucion local

```bash
cp .env.example .env
php artisan key:generate
php artisan migrate --seed
php artisan serve
```

La app Android usa por defecto:

```text
http://10.0.2.2:8000/api/
```

## Endpoints

```text
GET    /api/categories
POST   /api/categories
GET    /api/categories/{category}
PUT    /api/categories/{category}
DELETE /api/categories/{category}

GET    /api/events
POST   /api/events
GET    /api/events/{event}
PUT    /api/events/{event}
DELETE /api/events/{event}
```

## JSON de ejemplo

Crear categoria:

```json
{
  "name": "Tecnologia"
}
```

Crear evento:

```json
{
  "title": "Meetup Android",
  "description": "Encuentro sobre Retrofit y Laravel",
  "category_id": 1
}
```
