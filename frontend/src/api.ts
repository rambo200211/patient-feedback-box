import type { Feedback, FeedbackForm } from './types';

const API_URL = '/api/feedback';

export async function getFeedback(): Promise<Feedback[]> {

  const response = await fetch(API_URL);

  if (!response.ok) {
    throw new Error('Failed to load feedback');
  }

  return response.json();
}

export async function addFeedback(
  feedback: FeedbackForm
): Promise<Feedback> {

  const response = await fetch(API_URL, {
    method: 'POST',

    headers: {
      'Content-Type': 'application/json',
    },

    body: JSON.stringify(feedback),
  });

  if (!response.ok) {
    throw new Error('Failed to submit feedback');
  }

  return response.json();
}