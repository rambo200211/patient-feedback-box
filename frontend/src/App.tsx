import { useEffect, useState } from 'react';
import type { ChangeEvent, FormEvent } from 'react';

import type { Feedback, FeedbackForm } from './types';
import { getFeedback, addFeedback } from './api';

function App() {

  const [items, setItems] = useState<Feedback[]>([]);

  const [form, setForm] = useState<FeedbackForm>({
    name: '',
    message: '',
  });

  const [error, setError] = useState('');

  useEffect(() => {

    getFeedback()
      .then(setItems)
      .catch((err) => setError(err.message));

  }, []);

  function handleChange(
    event: ChangeEvent<HTMLInputElement | HTMLTextAreaElement>
  ) {

    const { name, value } = event.target;

    setForm((previous) => ({
      ...previous,
      [name]: value,
    }));
  }

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {

    event.preventDefault();

    setError('');

    const name = form.name.trim();
    const message = form.message.trim();

    if (!name || !message) {
      setError('Name and message are required');
      return;
    }

    try {

      const saved = await addFeedback({
        name,
        message,
      });

      setItems((previous) => [saved, ...previous]);

      setForm({
        name: '',
        message: '',
      });

    } catch (err) {

      setError(
        err instanceof Error
          ? err.message
          : 'Something went wrong'
      );
    }
  }

  return (

    <main className="container">

      <h1>Patient Feedback Box</h1>

      <form onSubmit={handleSubmit}>

        <label htmlFor="name">Patient Name</label>

        <input
          id="name"
          name="name"
          type="text"
          value={form.name}
          onChange={handleChange}
          maxLength={50}
        />

        <label htmlFor="message">Feedback Message</label>

        <textarea
          id="message"
          name="message"
          value={form.message}
          onChange={handleChange}
          maxLength={300}
          rows={4}
        />

        <button id="submit" type="submit">
          Submit Feedback
        </button>

      </form>

      {error && (
        <p id="error" className="error">
          {error}
        </p>
      )}

      <h2>Recent Feedback</h2>

      <ul id="feedback-list">

        {items.map((item) => (

          <li key={item.id}>

            <strong>{item.name}</strong>

            <p>{item.message}</p>

            <small>
              {new Date(item.createdAt).toLocaleString()}
            </small>

          </li>

        ))}

      </ul>

    </main>
  );
}

export default App;