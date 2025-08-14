package com.geocomply.client;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.google.android.gms.common.ConnectionResult;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;

public enum getMessage {
    engine_url("engine_url", (int) ""),
    engine_ip_url("engine_ip_url", (int) ""),
    engine_timeout("engine_timeout", 60, 0, Integer.MAX_VALUE),
    log_mac_addresses("log_mac_addresses", (int) ""),
    gzip_geopacket("gzip_geopacket", 0, 0, 1),
    retransmission_attempts_count("retransmission_attempts_count", 0, 0, Integer.MAX_VALUE),
    wifi_acc_limit("wifi_acc_limit", 280, 0, Integer.MAX_VALUE),
    android_rescanning_attempts_count("android_rescanning_attempts_count", 5, 0, Integer.MAX_VALUE),
    android_scanning_interval("android_scanning_interval", 30000, 0, Integer.MAX_VALUE),
    android_submit_wifi_aps("android_submit_wifi_aps", 1, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_submit_wifi_aps_additional_info_211("android_submit_wifi_aps_additional_info_211", 0, 0, 1),
    android_auto_wifi_on("android_auto_wifi_on", 1, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_min_wifiap_alert("android_min_wifiap_alert", 2, 1, Integer.MAX_VALUE),
    android_disabled_alert_mode("android_disabled_alert_mode", 1, 0, 2),
    android_send_primary_celltower("android_send_primary_celltower", 0, 0, 1),
    android_primary_celltower_record_period("android_primary_celltower_record_period", 300000, 0, Integer.MAX_VALUE),
    android_max_wifi_accuracy("android_max_wifi_accuracy", 280, 0, Integer.MAX_VALUE),
    android_record_more_location_scanning_events("android_record_more_location_scanning_events", 0, 0, 1),
    android_check_location_age("android_check_location_age", 0, 0, 1),
    android_location_acceptable_age_ms("android_location_acceptable_age_ms", Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_vpn_info("android_vpn_info", 0, 0, 1),
    android_proxy_info("android_proxy_info", 0, 0, 1),
    android_wifi_info("android_wifi_info", 0, 0, 1),
    android_wifi_additional_info("android_wifi_additional_info", 0, 0, 1),
    android_compat_mock("android_compat_mock", 1, 0, 1),
    android_submit_network_provider("android_submit_network_provider", 0, 0, 1),
    android_enable_indoor_geolocation("android_enable_indoor_geolocation", 0, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_indoor_beacon_scanning_time("android_indoor_beacon_scanning_time", 2000, 1, Integer.MAX_VALUE),
    ibeacon_uuid_list("ibeacon_uuid_list", (int) ""),
    android_indoor_max_beacon_scanning_interval("android_indoor_max_beacon_scanning_interval", 0, 0, Integer.MAX_VALUE),
    android_indoor_submit_with_no_data("android_indoor_submit_with_no_data", 1, 0, 1),
    android_indoor_enable_scan_location_data("android_indoor_enable_scan_location_data", 1, 0, 2),
    android_indoor_enable_scan_gps_data("android_indoor_enable_scan_gps_data", 1, 0, 1),
    android_ports_info("android_ports_info", 0, 0, 1),
    android_submit_installed_packages("android_submit_installed_packages", 0, 0, 1),
    android_categorize_installed_packages("android_categorize_installed_packages", 0, 0, 1),
    android_rom_build_info("android_rom_build_info", 0, 0, 1),
    android_rooted_rom_key("android_rooted_rom_key", (int) (String) ((Class) getCode.CancelReason(59 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 10682 - KeyEvent.getDeadChar(0, 0), (char) TextUtils.getOffsetAfter("", 0))).getField("valueOf").get((Object) null)),
    android_su_path("android_su_path", (int) ""),
    android_minimum_scanning_interval("android_minimum_scanning_interval", 1, 0, Integer.MAX_VALUE),
    android_max_gps_accuracy("android_max_gps_accuracy", 200, 0, Integer.MAX_VALUE),
    android_detect_cache_mock("android_detect_cache_mock", 0, 0, 1),
    android_use_network_provider("android_use_network_provider", 0, 0, 1),
    android_use_network_and_fused_providers("android_use_network_and_fused_providers", 0, 0, 1),
    android_send_interface_addresses("android_send_interface_addresses", 0, 0, 1),
    android_rooted_rom_processes("android_rooted_rom_processes", (int) ""),
    android_get_usage_apps("android_get_usage_apps", 0, 0, Integer.MAX_VALUE),
    android_root_disabled_method("android_root_disabled_method", (int) ""),
    android_root_experimental_methods("android_root_experimental_methods", (int) ""),
    android_magisk_paths_detection("android_magisk_paths_detection", (int) ""),
    android_bind_service_magisk_timeout("android_bind_service_magisk_timeout", 0, 0, Integer.MAX_VALUE),
    android_enable_user_input_restrictions("android_enable_user_input_restrictions", 0, 0, 1),
    android_phone_number_input_restrictions("android_phone_number_input_restrictions", (int) ""),
    android_reason_input_restrictions("android_reason_input_restrictions", (int) ""),
    android_user_id_input_restrictions("android_user_id_input_restrictions", (int) ""),
    android_custom_field_input_restrictions("android_custom_field_input_restrictions", (int) ""),
    android_check_dns("android_check_dns", 0, 0, 1),
    android_indoor_restart_ble_scanning("android_indoor_restart_ble_scanning", 1, 0, 1),
    android_indoor_collect_data_periodic("android_indoor_collect_data_periodic", 0, 0, Integer.MAX_VALUE),
    android_reuse_unchanged_data("android_reuse_unchanged_data", 0, 0, 1),
    android_indoor_return_successful_response("android_indoor_return_successful_response", 1, 0, 1),
    android_submit_cpu_info("android_submit_cpu_info", 0, 0, 1),
    android_submit_cpu_extra_info("android_submit_cpu_extra_info", 0, 0, 1),
    android_enable_hmac("android_enable_hmac", 0, 0, 1),
    android_honey_pot("android_honey_pot", 0, 0, 1),
    android_vm_external_dirs_data("android_vm_external_dirs_data", (int) "blue.utils,bstfolder,windows/BstSharedFolder,self/primary/windows/BstSharedFolder"),
    android_vm_external_dirs_root("android_vm_external_dirs_root", (int) "blue.utils,bstfolder"),
    android_collected_device_features("android_collected_device_features", (int) ""),
    android_monitoring_regions_260("android_monitoring_regions_260", (int) ""),
    android_trueip_over_cellular("android_trueip_over_cellular", 0, 0, 1),
    android_trueip_over_cellular_attempts("android_trueip_over_cellular_attempts", 0, 0, Integer.MAX_VALUE),
    android_trueip_over_cellular_timeout("android_trueip_over_cellular_timeout", 5000, 0, Integer.MAX_VALUE),
    android_require_background_location_permission("android_require_background_location_permission", 0, 0, 1),
    android_api_level_configurations("android_api_level_configurations", (int) ""),
    android_app_info_type("android_app_info_type", (int) ""),
    android_app_info_installer("android_app_info_installer", 0, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_app_info_permissions("android_app_info_permissions", (int) ""),
    android_app_info_permissions_required("android_app_info_permissions_required", 0, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_app_info_signature("android_app_info_signature", 0, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_maximum_retry_time("android_maximum_retry_time", 120, 0, Integer.MAX_VALUE),
    android_maximum_duration_since_transaction_starts("android_maximum_duration_since_transaction_starts", 0, 0, Integer.MAX_VALUE),
    android_submit_non_error_logs("android_submit_non_error_logs", 0, 0, 2),
    android_passive_location_limit("android_passive_location_limit", 0, 0, Integer.MAX_VALUE),
    android_non_critical_tags("android_non_critical_tags", (int) ""),
    android_device_data_caching_time("android_device_data_caching_time", 0, 0, Integer.MAX_VALUE),
    android_data_collection_alert_duration("android_data_collection_alert_duration", 0, 0, Integer.MAX_VALUE),
    android_wait_for_scan_wifi_aps("android_wait_for_scan_wifi_aps", 0, 0, 1),
    android_scan_wifi_aps_timeout("android_scan_wifi_aps_timeout", 2000, 0, Integer.MAX_VALUE),
    android_request_cell_info("android_request_cell_info", 0, 0, 1),
    android_collect_paired_bluetooth_devices_211("android_collect_paired_bluetooth_devices_211", 0, 0, 1),
    android_collect_ports_info_separately("android_collect_ports_info_separately", 0, 0, 1),
    android_collect_ports_info_timeout("android_collect_ports_info_timeout", 0, 0, Integer.MAX_VALUE),
    android_enable_logs_encryption(r256, 0, 0, 2),
    android_require_bluetooth_permissions("android_require_bluetooth_permissions", 0, 0, 2),
    android_require_approximate_location_permission("android_require_approximate_location_permission", 1, 0, 1),
    android_require_precise_location_permission("android_require_precise_location_permission", 1, 0, 1),
    android_reverse_engineer_artifacts("android_reverse_engineer_artifacts", (int) ""),
    android_reverse_engineering_detection_280("android_reverse_engineering_detection_280", 0, 0, 2),
    android_collect_accelerometer_data("android_collect_accelerometer_data", 0, 0, 1),
    android_accelerometer_data_threshold("android_accelerometer_data_threshold", (int) Float.MAX_VALUE),
    android_accelerometer_update_frequency("android_accelerometer_update_frequency", 60, 1, 120),
    android_accelerometer_maximum_record("android_accelerometer_maximum_record", 10, 1, Integer.MAX_VALUE),
    android_collect_gyroscope_data("android_collect_gyroscope_data", 0, 0, 1),
    android_gyroscope_data_threshold("android_gyroscope_data_threshold", (int) Float.MAX_VALUE),
    android_gyroscope_update_frequency("android_gyroscope_update_frequency", 60, 1, 120),
    android_gyroscope_maximum_record("android_gyroscope_maximum_record", 10, 1, Integer.MAX_VALUE),
    android_collect_barometer_data("android_collect_barometer_data", 0, 0, 1),
    android_barometer_data_pressure_threshold("android_barometer_data_pressure_threshold", (int) Float.MAX_VALUE),
    android_barometer_data_altitude_threshold("android_barometer_data_altitude_threshold", (int) Float.MAX_VALUE),
    android_barometer_update_frequency("android_barometer_update_frequency", 60, 0, 120),
    android_barometer_maximum_record("android_barometer_maximum_record", 10, 1, Integer.MAX_VALUE),
    android_collect_magnetometer_data("android_collect_magnetometer_data", 0, 0, 1),
    android_magnetometer_data_threshold("android_magnetometer_data_threshold", (int) Float.MAX_VALUE),
    android_magnetometer_update_frequency("android_magnetometer_update_frequency", 60, 1, 120),
    android_magnetometer_maximum_record("android_magnetometer_maximum_record", 10, 1, Integer.MAX_VALUE),
    android_myip_ping_interval("android_myip_ping_interval", 0, 0, Integer.MAX_VALUE),
    myip_timeout("myip_timeout", (int) Float.MAX_VALUE),
    myip_url("myip_url", (int) ""),
    android_blocked_xposed_modules("android_blocked_xposed_modules", (int) ""),
    android_xposed_classes_regex("android_xposed_classes_regex", (int) ""),
    android_package_searching_methods("android_package_searching_methods", (int) ""),
    android_code_injection_classes("android_code_injection_classes", (int) ""),
    android_root_app_package_names("android_root_app_package_names", (int) ""),
    android_collect_app_background_status("android_collect_app_background_status", 0, 0, 1),
    android_enable_sntp("android_enable_sntp", 0, 0, 1),
    android_sntp_host("android_sntp_host", (int) ""),
    android_sntp_timeout("android_sntp_timeout", ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, 0, Integer.MAX_VALUE),
    android_collect_mediadrm_id("android_collect_mediadrm_id", 0, 0, 1),
    android_collect_device_user_profile("android_collect_device_user_profile", 0, 0, 1),
    android_dualspace_app_private_path_patterns("android_dualspace_app_private_path_patterns", (int) ""),
    android_collect_battery_info("android_collect_battery_info", 0, 0, 1),
    android_enable_request_cancellation_capacity("android_enable_request_cancellation_capacity", 0, 0, 1),
    android_collect_screen_brightness_info("android_collect_screen_brightness_info", 0, 0, 1),
    android_enable_raw_gnss_measurement("android_enable_raw_gnss_measurement", 0, 0, 1),
    android_preferred_gnss_systems("android_preferred_gnss_systems", (int) ((String) r9[0]).intern()),
    android_gnss_raw_maximum_record("android_gnss_raw_maximum_record", 1, 1, Integer.MAX_VALUE),
    android_gnss_measurement_maximum_record("android_gnss_measurement_maximum_record", 4, 1, Integer.MAX_VALUE),
    android_gnss_signal_travel_time("android_gnss_signal_travel_time", (int) ""),
    android_gnss_fields_filter_json("android_gnss_fields_filter_json", (int) ""),
    android_collect_camera_info("android_collect_camera_info", 0, 0, 1),
    android_collect_sensor_general_info("android_collect_sensor_general_info", 0, 0, 1),
    android_sensor_info_filter("android_sensor_info_filter", (int) ""),
    android_collect_nfc_info("android_collect_nfc_info", 0, 0, 1),
    android_collect_physical_screen_size("android_collect_physical_screen_size", 0, 0, 1),
    android_collect_audio_outputs_211("android_collect_audio_outputs_211", 0, 0, 1),
    android_app_info_components("android_app_info_components", 0, 0, 1),
    android_app_info_full_permissions("android_app_info_full_permissions", 0, 0, 1),
    android_app_info_installer_filter("android_app_info_installer_filter", (int) ""),
    android_app_info_max_component_names("android_app_info_max_component_names", 5, 0, Integer.MAX_VALUE),
    android_collect_sim_info("android_collect_sim_info", 0, 0, 1),
    android_collect_manufacture_display_info("android_collect_manufacture_display_info", 0, 0, 1),
    android_collect_device_hardware_info("android_collect_device_hardware_info", 0, 0, 1),
    android_collect_device_config_data("android_collect_device_config_data", 0, 0, 1),
    android_location_request_priority("android_location_request_priority", 0, 0, 3),
    android_collect_google_service_framework_id("android_collect_google_service_framework_id", 0, 0, 1),
    android_collect_device_properties_info("android_collect_device_properties_info", (int) ""),
    android_collect_media_codec_info_213("android_collect_media_codec_info_213", 0, 0, 1),
    android_write_log_asynchronously("android_write_log_asynchronously", 0, 0, 1),
    android_collect_airplane_mode_status("android_collect_airplane_mode_status", 0, 0, 1),
    android_collect_play_services_info("android_collect_play_services_info", 0, 0, 1),
    android_run_devicedata_tasks_concurrently_211("android_run_devicedata_tasks_concurrently_211", 0, 0, 1),
    android_location_providers_warming_up_duration_ms_211("android_location_providers_warming_up_duration_ms_211", 0, 0, 30000),
    hashCode("android_requires_reason_code", 0, 0, 1),
    android_add_latest_ip_change_info("android_add_latest_ip_change_info", 0, 0, 1),
    pvs_url("pvs_url", (int) ""),
    pvs_client_timeout_ms("pvs_client_timeout_ms", 0, 0, Integer.MAX_VALUE),
    pvs_cloud_project_number("pvs_cloud_project_number", (int) ""),
    android_pvs_enabled_212("android_pvs_enabled_212", 0, 0, 1),
    android_pvs_retry_attempts("android_pvs_retry_attempts", 0, 0, Integer.MAX_VALUE),
    android_pvs_recheck_interval_s("android_pvs_recheck_interval_s", 0, 0, Integer.MAX_VALUE),
    android_pvs_maximum_waiting_duration_ms("android_pvs_maximum_waiting_duration_ms", 0, 0, Integer.MAX_VALUE),
    android_pvs_long_maximum_waiting_duration_ms("android_pvs_long_maximum_waiting_duration_ms", 0, 0, Integer.MAX_VALUE),
    android_pvs_response_client_valid_time_m("android_pvs_response_client_valid_time_m", 0, 0, Integer.MAX_VALUE),
    android_prescan_wifiaps_configs("android_prescan_wifiaps_configs", (int) ""),
    android_location_providers_warming_up_geolocate_in("android_location_providers_warming_up_geolocate_in", 0, 0, 1),
    android_location_providers_warming_up_geolocate_in_adjustment_ms("android_location_providers_warming_up_geolocate_in_adjustment_ms", 0, -60000, SrvAppDelegateImpl.MILLIS_IN_MINUTE),
    android_adaptive_configuration_levels_json_213("android_adaptive_configuration_levels_json_213", (int) ""),
    android_adaptive_configuration_max_geolocate_in_level_name("android_adaptive_configuration_max_geolocate_in_level_name", (int) ""),
    android_maximum_geolocate_in("android_maximum_geolocate_in", 0, 0, Integer.MAX_VALUE),
    android_collect_device_security_settings("android_collect_device_security_settings", 0, 0, 1),
    android_collect_security_providers("android_collect_security_providers", 0, 0, 1),
    android_collect_security_provider_algorithms("android_collect_security_provider_algorithms", 0, 0, 1),
    android_potential_invalid_xml_tags("android_potential_invalid_xml_tags", (int) ""),
    android_collect_reboot_times("android_collect_reboot_times", 0, 0, 1),
    android_recorded_reboot_time_limit_m("android_recorded_reboot_time_limit_m", 1440, 0, Integer.MAX_VALUE),
    android_collect_geolocation_screen_info("android_collect_geolocation_screen_info", 0, 0, 1),
    android_app_info_version("android_app_info_version", 0, 0, 1),
    android_app_info_always_collect_operator("android_app_info_always_collect_operator", 0, 0, 1),
    android_app_info_suspicious_signature("android_app_info_suspicious_signature", (int) ""),
    android_location_providers_warming_up_screen("android_location_providers_warming_up_screen", 0, 0, 1),
    android_location_providers_warming_up_screen_json("android_location_providers_warming_up_screen_json", (int) ""),
    android_collect_device_settings_info("android_collect_device_settings_info", 0, 0, 1),
    android_collect_last_warmed_up_location_data("android_collect_last_warmed_up_location_data", 0, 0, 1),
    android_old_location_data_categorization_213("android_old_location_data_categorization_213", 0, 0, 1),
    android_old_location_data_acceptable_age_ms("android_old_location_data_acceptable_age_ms", 0, Integer.MIN_VALUE, Integer.MAX_VALUE),
    android_collect_operator_app_signature_in_other_ways("android_collect_operator_app_signature_in_other_ways", 0, 0, 1),
    android_old_location_data_acceptable_distance_m("android_old_location_data_acceptable_distance_m", (int) Float.MAX_VALUE),
    android_old_location_data_acceptable_accuracy_m("android_old_location_data_acceptable_accuracy_m", (int) 10000.0f),
    android_delay_time_check_old_location_data_ms("android_delay_time_check_old_location_data_ms", 2000, 1000, Integer.MAX_VALUE),
    android_list_of_condition_sets_for_old_locations_json("android_list_of_condition_sets_for_old_locations_json", (int) ""),
    android_possible_max_speed("android_possible_max_speed", 50, 0, 200),
    android_circle_safe_zones_json("android_circle_safe_zones_json", (int) ""),
    pvs_key("pvs_key", (int) ""),
    android_carbon_flow("android_carbon_flow", 0, 0, 1),
    android_stop_location_scanning_in_background("android_stop_location_scanning_in_background", 0, 0, 1),
    android_support_config_flow_v2("android_support_config_flow_v2", 0, 0, 1),
    android_keep_cached_config_for_special_errors("android_keep_cached_config_for_special_errors", 0, 0, 1),
    android_location_providers_warming_up_init("android_location_providers_warming_up_init", 0, 0, 1),
    android_location_providers_warming_up_get_configs("android_location_providers_warming_up_get_configs", 0, 0, 1),
    android_whitelisted_testing_apps("android_whitelisted_testing_apps", (int) "com.geocomply.app"),
    android_close_to_inclusion_border_config_level_name("android_close_to_inclusion_border_config_level_name", (int) ""),
    android_close_to_inclusion_border_maximum_time_between_2_transactions("android_close_to_inclusion_border_maximum_time_between_2_transactions", 0, 0, Integer.MAX_VALUE),
    android_await_internet_connection_timeout_ms("android_await_internet_connection_timeout_ms", 30000, 0, 30000);
    
    private static int getForegroundServiceType = 1;
    private static int onRebind;
    private static int stopForeground;
    private String getApplication;
    private int onConfigurationChanged;
    private Object onTaskRemoved;
    private Object onTrimMemory;
    private Object onUnbind;

    static {
        int i10 = getForegroundServiceType + 27;
        stopForeground = i10 % 128;
        int i11 = i10 % 2;
    }

    private getMessage(String str, String str2) {
        this.getApplication = str;
        this.onUnbind = str2;
        this.onConfigurationChanged = 1;
    }

    static void getMessage() {
        onRebind = 55;
    }

    public final String BuildConfig() {
        int i10 = getForegroundServiceType;
        int i11 = i10 + 13;
        stopForeground = i11 % 128;
        int i12 = i11 % 2;
        String str = this.getApplication;
        int i13 = i10 + 105;
        stopForeground = i13 % 128;
        if ((i13 % 2 != 0 ? 'O' : '0') != 'O') {
            return str;
        }
        int i14 = 65 / 0;
        return str;
    }

    public final int CancelReason() {
        int i10 = stopForeground + 61;
        getForegroundServiceType = i10 % 128;
        int i11 = i10 % 2;
        int intValue = ((Integer) this.onTaskRemoved).intValue();
        int i12 = stopForeground + 49;
        getForegroundServiceType = i12 % 128;
        if (!(i12 % 2 == 0)) {
            return intValue;
        }
        throw null;
    }

    public final float CustomFields() {
        char c10 = 7;
        int i10 = stopForeground + 7;
        getForegroundServiceType = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '7';
        }
        float floatValue = ((Float) this.onTrimMemory).floatValue();
        if (c10 == '7') {
            int i11 = 44 / 0;
        }
        return floatValue;
    }

    public final int fromCode() {
        int i10 = stopForeground + 99;
        getForegroundServiceType = i10 % 128;
        if ((i10 % 2 == 0 ? '=' : 27) != '=') {
            return ((Integer) this.onTrimMemory).intValue();
        }
        int i11 = 25 / 0;
        return ((Integer) this.onTrimMemory).intValue();
    }

    public final int getCode() {
        int i10 = getForegroundServiceType;
        int i11 = i10 + 71;
        stopForeground = i11 % 128;
        int i12 = i11 % 2;
        int i13 = this.onConfigurationChanged;
        int i14 = i10 + 75;
        stopForeground = i14 % 128;
        if (!(i14 % 2 != 0)) {
            return i13;
        }
        throw null;
    }

    public final Object put() {
        int i10 = getForegroundServiceType;
        int i11 = i10 + 13;
        stopForeground = i11 % 128;
        int i12 = i11 % 2;
        Object obj = this.onUnbind;
        int i13 = i10 + 67;
        stopForeground = i13 % 128;
        int i14 = i13 % 2;
        return obj;
    }

    public static getMessage values(String str) {
        getMessage[] values = values();
        int length = values.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (!(i10 < length)) {
                return null;
            }
            getMessage getmessage = values[i10];
            if (getmessage.BuildConfig().equals(str)) {
                int i11 = stopForeground + 99;
                int i12 = i11 % 128;
                getForegroundServiceType = i12;
                if (i11 % 2 != 0) {
                    int i13 = i12 + 15;
                    stopForeground = i13 % 128;
                    if (i13 % 2 == 0) {
                        z10 = true;
                    }
                    if (z10) {
                        return getmessage;
                    }
                    throw null;
                }
                throw null;
            }
            i10++;
            int i14 = getForegroundServiceType + 105;
            stopForeground = i14 % 128;
            int i15 = i14 % 2;
        }
    }

    public final float valueOf() {
        int i10 = stopForeground + 35;
        getForegroundServiceType = i10 % 128;
        if (i10 % 2 != 0) {
            return ((Float) this.onTaskRemoved).floatValue();
        }
        int i11 = 27 / 0;
        return ((Float) this.onTaskRemoved).floatValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(java.lang.String r6, boolean r7, int r8, int r9, int r10, java.lang.Object[] r11) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.geocomply.internal.WorkManager.CancelReason
            monitor-enter(r0)
            char[] r1 = new char[r9]     // Catch:{ all -> 0x0067 }
            r2 = 0
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x0010:
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r3 >= r9) goto L_0x002f
            char r3 = r6[r3]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.valueOf = r3     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            int r4 = com.geocomply.internal.WorkManager.valueOf     // Catch:{ all -> 0x0067 }
            int r4 = r4 + r10
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            char r4 = r1[r3]     // Catch:{ all -> 0x0067 }
            int r5 = onRebind     // Catch:{ all -> 0x0067 }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            com.geocomply.internal.WorkManager.values = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0010
        L_0x002f:
            if (r8 <= 0) goto L_0x0046
            com.geocomply.internal.WorkManager.BuildConfig = r8     // Catch:{ all -> 0x0067 }
            char[] r6 = new char[r9]     // Catch:{ all -> 0x0067 }
            java.lang.System.arraycopy(r1, r2, r6, r2, r9)     // Catch:{ all -> 0x0067 }
            int r8 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r9 - r8
            java.lang.System.arraycopy(r6, r2, r1, r10, r8)     // Catch:{ all -> 0x0067 }
            int r8 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r9 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r10)     // Catch:{ all -> 0x0067 }
        L_0x0046:
            if (r7 == 0) goto L_0x005e
            char[] r6 = new char[r9]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x004c:
            int r7 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r7 >= r9) goto L_0x005d
            int r8 = r9 - r7
            int r8 = r8 + -1
            char r8 = r1[r8]     // Catch:{ all -> 0x0067 }
            r6[r7] = r8     // Catch:{ all -> 0x0067 }
            int r7 = r7 + 1
            com.geocomply.internal.WorkManager.values = r7     // Catch:{ all -> 0x0067 }
            goto L_0x004c
        L_0x005d:
            r1 = r6
        L_0x005e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0067 }
            r6.<init>(r1)     // Catch:{ all -> 0x0067 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            r11[r2] = r6
            return
        L_0x0067:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.getMessage.valueOf(java.lang.String, boolean, int, int, int, java.lang.Object[]):void");
    }

    private getMessage(String str, int i10, int i11, int i12) {
        this.getApplication = str;
        this.onUnbind = Integer.valueOf(i10);
        this.onConfigurationChanged = 0;
        this.onTrimMemory = Integer.valueOf(i11);
        this.onTaskRemoved = Integer.valueOf(i12);
    }

    private getMessage(String str, float f10) {
        this.getApplication = str;
        Float valueOf = Float.valueOf(0.0f);
        this.onUnbind = valueOf;
        this.onConfigurationChanged = 2;
        this.onTrimMemory = valueOf;
        this.onTaskRemoved = Float.valueOf(f10);
    }
}
