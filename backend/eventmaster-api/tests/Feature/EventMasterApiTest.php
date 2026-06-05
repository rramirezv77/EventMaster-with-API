<?php

namespace Tests\Feature;

use App\Models\Category;
use Illuminate\Foundation\Testing\RefreshDatabase;
use Tests\TestCase;

class EventMasterApiTest extends TestCase
{
    use RefreshDatabase;

    public function test_categories_can_be_created_and_listed(): void
    {
        $this->postJson('/api/categories', ['name' => 'Charlas'])
            ->assertCreated()
            ->assertJsonPath('name', 'Charlas');

        $this->getJson('/api/categories')
            ->assertOk()
            ->assertJsonFragment(['name' => 'Charlas']);
    }

    public function test_events_include_category_name(): void
    {
        $category = Category::create(['name' => 'Tecnologia']);

        $this->postJson('/api/events', [
            'title' => 'Meetup Android',
            'description' => 'Integracion de Retrofit con Laravel.',
            'category_id' => $category->id,
        ])->assertCreated()
            ->assertJsonPath('category_name', 'Tecnologia');

        $this->getJson('/api/events')
            ->assertOk()
            ->assertJsonFragment([
                'title' => 'Meetup Android',
                'category_name' => 'Tecnologia',
            ]);
    }

    public function test_event_requires_an_existing_category(): void
    {
        $this->postJson('/api/events', [
            'title' => 'Evento invalido',
            'description' => 'No tiene categoria valida.',
            'category_id' => 999,
        ])->assertUnprocessable()
            ->assertJsonValidationErrors('category_id');
    }
}
