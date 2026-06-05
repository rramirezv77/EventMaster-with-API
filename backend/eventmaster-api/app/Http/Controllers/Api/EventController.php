<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Http\Requests\StoreEventRequest;
use App\Http\Requests\UpdateEventRequest;
use App\Models\Event;
use Illuminate\Http\JsonResponse;
use Illuminate\Http\Response;
use Illuminate\Support\Collection;

class EventController extends Controller
{
    public function index(): JsonResponse
    {
        $events = Event::query()
            ->with('category')
            ->join('categories', 'categories.id', '=', 'events.category_id')
            ->orderBy('categories.name')
            ->orderBy('events.title')
            ->select('events.*')
            ->get();

        return response()->json($this->serializeCollection($events));
    }

    public function store(StoreEventRequest $request): JsonResponse
    {
        $event = Event::create($request->validated());

        return response()->json($this->serializeEvent($event), Response::HTTP_CREATED);
    }

    public function show(Event $event): JsonResponse
    {
        return response()->json($this->serializeEvent($event));
    }

    public function update(UpdateEventRequest $request, Event $event): JsonResponse
    {
        $event->update($request->validated());

        return response()->json($this->serializeEvent($event));
    }

    public function destroy(Event $event): Response
    {
        $event->delete();

        return response()->noContent();
    }

    private function serializeCollection(Collection $events): Collection
    {
        return $events->map(fn (Event $event) => $this->serializeEvent($event));
    }

    private function serializeEvent(Event $event): array
    {
        $event->loadMissing('category');

        return [
            'id' => $event->id,
            'title' => $event->title,
            'description' => $event->description,
            'category_id' => $event->category_id,
            'category_name' => $event->category?->name,
            'created_at' => $event->created_at,
            'updated_at' => $event->updated_at,
        ];
    }
}
