-- Add location column to vehicles table
ALTER TABLE vehicles ADD COLUMN location VARCHAR(255) NULL;

-- Update existing records to have a default location if needed
UPDATE vehicles SET location = 'Not Specified' WHERE location IS NULL;
