local counter_count_key = KEYS[1]
local counter_timestamp_key = KEYS[2]
local verify_captcha_id = KEYS[3]
local verify_captcha_threshold = tonumber(ARGV[1])
local current_time_millis = tonumber(ARGV[2])
local verify_captcha_id_expire_time = tonumber(ARGV[3])
local always_verify_captcha = tonumber(ARGV[4])
local differenceValue = 1000
local limit_duration = 1000 -- 限流持续时间(毫秒)

if always_verify_captcha == 1 then
    redis.call('set', verify_captcha_id,'yes')
    redis.call('expire',verify_captcha_id,verify_captcha_id_expire_time)
    return 'true'
end

-- 检查是否存在限流标记 (使用全局限流键)
local limit_flag_key = "register:limit:global"
local limit_start_time = redis.call('get', limit_flag_key)

if limit_start_time then
    -- 检查限流是否仍在生效期内
    if current_time_millis - tonumber(limit_start_time) < limit_duration then
        redis.call('set', verify_captcha_id,'yes')
        redis.call('expire',verify_captcha_id,verify_captcha_id_expire_time)
        return 'true'
    else
        -- 限流期结束，删除限流标记
        redis.call('del', limit_flag_key)
    end
end

local count = tonumber(redis.call('get', counter_count_key) or "0")
local lastResetTime = tonumber(redis.call('get', counter_timestamp_key) or "0")

-- 检查是否需要重置计数器（按秒计算）
if current_time_millis - lastResetTime >= differenceValue then
    count = 0
    redis.call('set', counter_count_key, count)
    redis.call('set', counter_timestamp_key, current_time_millis)
end

-- 增加计数器
count = count + 1

-- 检查是否超过阈值
if count > verify_captcha_threshold then
    -- 设置限流标记和开始时间
    redis.call('set', limit_flag_key, current_time_millis)
    redis.call('expire', limit_flag_key, limit_duration/1000)
    redis.call('set', verify_captcha_id,'yes')
    redis.call('expire',verify_captcha_id,verify_captcha_id_expire_time)
    return 'true'
end

redis.call('set', counter_count_key, count)
redis.call('set',verify_captcha_id,'no')
redis.call('expire',verify_captcha_id,verify_captcha_id_expire_time)
return 'false'