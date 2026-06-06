# EventMaster - Tarea 4

Implementacion de la Unidad IV:

- API REST con Laravel para categorias y eventos.
- App Android con Retrofit consumiendo la API remota.
- Persistencia remota en lugar de Room.

## Backend Laravel

```bash
cd backend/eventmaster-api
cp .env.example .env
composer install
php artisan key:generate
php artisan migrate --seed
php artisan serve
```

Endpoints principales:

```text
GET    /api/categories
POST   /api/categories
GET    /api/events
POST   /api/events
GET    /api/events/{event}
```

## App Android

La app apunta por defecto a:

```text
http://10.0.2.2:8000/api/
```

Ese host permite que el emulador Android se conecte al servidor Laravel local. Si se usa un dispositivo fisico, cambia `EVENTMASTER_API_BASE_URL` en `app/build.gradle.kts` por la IP del computador en la red local.

## Verificacion

```bash
cd backend/eventmaster-api
php artisan test
```

```bash
./gradlew test
```
