-- Migration: Replace category_scores with tags column

-- Drop the old column and add the new one
ALTER TABLE daily_journals DROP COLUMN IF EXISTS category_scores;

-- Add tags column if it doesn't exist
ALTER TABLE daily_journals ADD COLUMN IF NOT EXISTS tags JSONB DEFAULT '[]'::jsonb;
