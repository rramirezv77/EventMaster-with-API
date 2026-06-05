<?php

namespace Database\Seeders;

use App\Models\Category;
use App\Models\Event;
use Illuminate\Database\Seeder;

class DatabaseSeeder extends Seeder
{
    /**
     * Seed the application's database.
     */
    public function run(): void
    {
        $categories = collect([
            'music' => "M\u{00fa}sica",
            'technology' => "Tecnolog\u{00ed}a",
            'sports' => 'Deportes',
        ])->mapWithKeys(function (string $name, string $key) {
            return [$key => Category::firstOrCreate(['name' => $name])];
        });

        Event::firstOrCreate(
            ['title' => 'Concierto local'],
            [
                'description' => 'Presentacion musical abierta a la comunidad.',
                'category_id' => $categories['music']->id,
            ],
        );

        Event::firstOrCreate(
            ['title' => 'Meetup Android'],
            [
                'description' => 'Encuentro sobre desarrollo movil y APIs REST.',
                'category_id' => $categories['technology']->id,
            ],
        );

        Event::firstOrCreate(
            ['title' => 'Torneo deportivo'],
            [
                'description' => 'Competencia recreativa para equipos locales.',
                'category_id' => $categories['sports']->id,
            ],
        );
    }
}
