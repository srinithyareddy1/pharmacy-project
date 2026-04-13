#!/bin/bash

echo "Patching pg_hba.conf to use trust..."
sudo cp /Library/PostgreSQL/18/data/pg_hba.conf /Library/PostgreSQL/18/data/pg_hba.conf.bak
sudo sed -i '' 's/scram-sha-256/trust/g' /Library/PostgreSQL/18/data/pg_hba.conf
sudo sed -i '' 's/md5/trust/g' /Library/PostgreSQL/18/data/pg_hba.conf

echo "Reloading postgres to apply trust mode..."
sudo -u postgres /Library/PostgreSQL/18/bin/pg_ctl reload -D /Library/PostgreSQL/18/data
sleep 2

echo "Resetting srinithyareddy password and ensuring the user and DB exist..."
/Library/PostgreSQL/18/bin/psql -U postgres -d postgres -c "CREATE USER srinithyareddy WITH SUPERUSER PASSWORD 'Nithya@888';" || true
/Library/PostgreSQL/18/bin/psql -U postgres -d postgres -c "ALTER USER srinithyareddy WITH SUPERUSER PASSWORD 'Nithya@888';"
/Library/PostgreSQL/18/bin/psql -U postgres -d postgres -c "CREATE DATABASE pharmacy_db OWNER srinithyareddy;" || true
/Library/PostgreSQL/18/bin/psql -U postgres -d postgres -c "ALTER DATABASE pharmacy_db OWNER TO srinithyareddy;"

echo "Restoring pg_hba.conf configuration..."
sudo mv /Library/PostgreSQL/18/data/pg_hba.conf.bak /Library/PostgreSQL/18/data/pg_hba.conf
sudo -u postgres /Library/PostgreSQL/18/bin/pg_ctl reload -D /Library/PostgreSQL/18/data

echo "✅ Database password reset to Nithya@888 and pharmacy_db created successfully!"
