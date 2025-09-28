create table time_slots (
  id uuid primary key,
  calendar_id uuid not null,
  start_at timestamptz not null,
  end_at timestamptz not null,
  status text not null,
  meeting_id uuid null,
  version int not null default 0
);

create index idx_slots_cal_time on time_slots(calendar_id, start_at, end_at);
