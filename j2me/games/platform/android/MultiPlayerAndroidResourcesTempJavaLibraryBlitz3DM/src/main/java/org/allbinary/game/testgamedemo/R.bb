; jpackage org.allbinary.game.testgamedemo
; jclass R extends Object
Global R__sinit% = 0
Function R__clinit%()
    If (R__sinit <> 0) Then
        Return 0
    EndIf
    R__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function R__initFields%(this%)
    Return 0
    Return 0
End Function
Function R__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return R__initFields(this)
    Return 0
End Function
Function R__new_0%()
    Local this%
    R__clinit()
    this = jnew(jcid_R, jsize_R)
    R__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass attr extends Object
; jouter attr R
Global attr__sinit% = 0
Function attr__clinit%()
    If (attr__sinit <> 0) Then
        Return 0
    EndIf
    attr__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function attr__initFields%(this%)
    Return 0
    Return 0
End Function
Function attr__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return attr__initFields(this)
    Return 0
End Function
Function attr__new_0%()
    Local this%
    attr__clinit()
    this = jnew(jcid_attr, jsize_attr)
    attr__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass drawable extends Object
; jouter drawable R
Global drawable__sinit% = 0
Global drawable__sv_testgamedemo_icon% = 0
Function drawable__sget_testgamedemo_icon%()
    drawable__clinit()
    Return drawable__sv_testgamedemo_icon
    Return 0
End Function
Function drawable__sset_testgamedemo_icon%(v%)
    drawable__clinit()
    drawable__sv_testgamedemo_icon = v
    Return v
    Return 0
End Function
Global drawable__sv_testgamedemo_wait_256_by_256% = 0
Function drawable__sget_testgamedemo_wait_256_by_256%()
    drawable__clinit()
    Return drawable__sv_testgamedemo_wait_256_by_256
    Return 0
End Function
Function drawable__sset_testgamedemo_wait_256_by_256%(v%)
    drawable__clinit()
    drawable__sv_testgamedemo_wait_256_by_256 = v
    Return v
    Return 0
End Function
Function drawable__clinit%()
    If (drawable__sinit <> 0) Then
        Return 0
    EndIf
    drawable__sinit = 1
    Object__clinit()
    drawable__sv_testgamedemo_icon = 2130837504
    drawable__sv_testgamedemo_wait_256_by_256 = 2130837505
    Return 0
    Return 0
End Function
Function drawable__initFields%(this%)
    Return 0
    Return 0
End Function
Function drawable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return drawable__initFields(this)
    Return 0
End Function
Function drawable__new_0%()
    Local this%
    drawable__clinit()
    this = jnew(jcid_drawable, jsize_drawable)
    drawable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass id extends Object
; jouter id R
Global id__sinit% = 0
Global id__sv_ad_area_bottom% = 0
Function id__sget_ad_area_bottom%()
    id__clinit()
    Return id__sv_ad_area_bottom
    Return 0
End Function
Function id__sset_ad_area_bottom%(v%)
    id__clinit()
    id__sv_ad_area_bottom = v
    Return v
    Return 0
End Function
Global id__sv_ad_area_left% = 0
Function id__sget_ad_area_left%()
    id__clinit()
    Return id__sv_ad_area_left
    Return 0
End Function
Function id__sset_ad_area_left%(v%)
    id__clinit()
    id__sv_ad_area_left = v
    Return v
    Return 0
End Function
Global id__sv_ad_area_right% = 0
Function id__sget_ad_area_right%()
    id__clinit()
    Return id__sv_ad_area_right
    Return 0
End Function
Function id__sset_ad_area_right%(v%)
    id__clinit()
    id__sv_ad_area_right = v
    Return v
    Return 0
End Function
Global id__sv_ad_area_top% = 0
Function id__sget_ad_area_top%()
    id__clinit()
    Return id__sv_ad_area_top
    Return 0
End Function
Function id__sset_ad_area_top%(v%)
    id__clinit()
    id__sv_ad_area_top = v
    Return v
    Return 0
End Function
Global id__sv_testgamedemo% = 0
Function id__sget_testgamedemo%()
    id__clinit()
    Return id__sv_testgamedemo
    Return 0
End Function
Function id__sset_testgamedemo%(v%)
    id__clinit()
    id__sv_testgamedemo = v
    Return v
    Return 0
End Function
Global id__sv_testgamedemo_gl% = 0
Function id__sget_testgamedemo_gl%()
    id__clinit()
    Return id__sv_testgamedemo_gl
    Return 0
End Function
Function id__sset_testgamedemo_gl%(v%)
    id__clinit()
    id__sv_testgamedemo_gl = v
    Return v
    Return 0
End Function
Function id__clinit%()
    If (id__sinit <> 0) Then
        Return 0
    EndIf
    id__sinit = 1
    Object__clinit()
    id__sv_ad_area_bottom = 2131099650
    id__sv_ad_area_left = 2131099651
    id__sv_ad_area_right = 2131099652
    id__sv_ad_area_top = 2131099649
    id__sv_testgamedemo = 2131099648
    id__sv_testgamedemo_gl = 2131099653
    Return 0
    Return 0
End Function
Function id__initFields%(this%)
    Return 0
    Return 0
End Function
Function id__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return id__initFields(this)
    Return 0
End Function
Function id__new_0%()
    Local this%
    id__clinit()
    this = jnew(jcid_id, jsize_id)
    id__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass layout extends Object
; jouter layout R
Global layout__sinit% = 0
Global layout__sv_testgamedemo_ad_overlay_layout% = 0
Function layout__sget_testgamedemo_ad_overlay_layout%()
    layout__clinit()
    Return layout__sv_testgamedemo_ad_overlay_layout
    Return 0
End Function
Function layout__sset_testgamedemo_ad_overlay_layout%(v%)
    layout__clinit()
    layout__sv_testgamedemo_ad_overlay_layout = v
    Return v
    Return 0
End Function
Global layout__sv_testgamedemo_gl_layout% = 0
Function layout__sget_testgamedemo_gl_layout%()
    layout__clinit()
    Return layout__sv_testgamedemo_gl_layout
    Return 0
End Function
Function layout__sset_testgamedemo_gl_layout%(v%)
    layout__clinit()
    layout__sv_testgamedemo_gl_layout = v
    Return v
    Return 0
End Function
Global layout__sv_testgamedemo_layout% = 0
Function layout__sget_testgamedemo_layout%()
    layout__clinit()
    Return layout__sv_testgamedemo_layout
    Return 0
End Function
Function layout__sset_testgamedemo_layout%(v%)
    layout__clinit()
    layout__sv_testgamedemo_layout = v
    Return v
    Return 0
End Function
Function layout__clinit%()
    If (layout__sinit <> 0) Then
        Return 0
    EndIf
    layout__sinit = 1
    Object__clinit()
    layout__sv_testgamedemo_ad_overlay_layout = 2130903040
    layout__sv_testgamedemo_gl_layout = 2130903041
    layout__sv_testgamedemo_layout = 2130903042
    Return 0
    Return 0
End Function
Function layout__initFields%(this%)
    Return 0
    Return 0
End Function
Function layout__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return layout__initFields(this)
    Return 0
End Function
Function layout__new_0%()
    Local this%
    layout__clinit()
    this = jnew(jcid_layout, jsize_layout)
    layout__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass raw extends Object
; jouter raw R
Global raw__sinit% = 0
Global raw__sv_error% = 0
Function raw__sget_error%()
    raw__clinit()
    Return raw__sv_error
    Return 0
End Function
Function raw__sset_error%(v%)
    raw__clinit()
    raw__sv_error = v
    Return v
    Return 0
End Function
Global raw__sv_licenseinitdata% = 0
Function raw__sget_licenseinitdata%()
    raw__clinit()
    Return raw__sv_licenseinitdata
    Return 0
End Function
Function raw__sset_licenseinitdata%(v%)
    raw__clinit()
    raw__sv_licenseinitdata = v
    Return v
    Return 0
End Function
Global raw__sv_partner% = 0
Function raw__sget_partner%()
    raw__clinit()
    Return raw__sv_partner
    Return 0
End Function
Function raw__sset_partner%(v%)
    raw__clinit()
    raw__sv_partner = v
    Return v
    Return 0
End Function
Global raw__sv_select% = 0
Function raw__sget_select%()
    raw__clinit()
    Return raw__sv_select
    Return 0
End Function
Function raw__sset_select%(v%)
    raw__clinit()
    raw__sv_select = v
    Return v
    Return 0
End Function
Global raw__sv_test% = 0
Function raw__sget_test%()
    raw__clinit()
    Return raw__sv_test
    Return 0
End Function
Function raw__sset_test%(v%)
    raw__clinit()
    raw__sv_test = v
    Return v
    Return 0
End Function
Global raw__sv_testgamedemo_wait_256_by_256% = 0
Function raw__sget_testgamedemo_wait_256_by_256%()
    raw__clinit()
    Return raw__sv_testgamedemo_wait_256_by_256
    Return 0
End Function
Function raw__sset_testgamedemo_wait_256_by_256%(v%)
    raw__clinit()
    raw__sv_testgamedemo_wait_256_by_256 = v
    Return v
    Return 0
End Function
Global raw__sv_ouya_a% = 0
Function raw__sget_ouya_a%()
    raw__clinit()
    Return raw__sv_ouya_a
    Return 0
End Function
Function raw__sset_ouya_a%(v%)
    raw__clinit()
    raw__sv_ouya_a = v
    Return v
    Return 0
End Function
Global raw__sv_ouya_key% = 0
Function raw__sget_ouya_key%()
    raw__clinit()
    Return raw__sv_ouya_key
    Return 0
End Function
Function raw__sset_ouya_key%(v%)
    raw__clinit()
    raw__sv_ouya_key = v
    Return v
    Return 0
End Function
Global raw__sv_ouya_o% = 0
Function raw__sget_ouya_o%()
    raw__clinit()
    Return raw__sv_ouya_o
    Return 0
End Function
Function raw__sset_ouya_o%(v%)
    raw__clinit()
    raw__sv_ouya_o = v
    Return v
    Return 0
End Function
Global raw__sv_ouya_u% = 0
Function raw__sget_ouya_u%()
    raw__clinit()
    Return raw__sv_ouya_u
    Return 0
End Function
Function raw__sset_ouya_u%(v%)
    raw__clinit()
    raw__sv_ouya_u = v
    Return v
    Return 0
End Function
Global raw__sv_ouya_y% = 0
Function raw__sget_ouya_y%()
    raw__clinit()
    Return raw__sv_ouya_y
    Return 0
End Function
Function raw__sset_ouya_y%(v%)
    raw__clinit()
    raw__sv_ouya_y = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_128_by_128% = 0
Function raw__sget_touch_button_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_64_by_64% = 0
Function raw__sget_touch_button_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_create_128_by_128% = 0
Function raw__sget_touch_button_create_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_create_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_create_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_create_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_create_64_by_64% = 0
Function raw__sget_touch_button_create_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_create_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_create_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_create_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_down_arrow_128_by_128% = 0
Function raw__sget_touch_button_down_arrow_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_down_arrow_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_down_arrow_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_down_arrow_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_down_arrow_64_by_64% = 0
Function raw__sget_touch_button_down_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_down_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_down_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_down_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_generic_action_128_by_128% = 0
Function raw__sget_touch_button_generic_action_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_generic_action_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_generic_action_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_generic_action_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_generic_action_64_by_64% = 0
Function raw__sget_touch_button_generic_action_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_generic_action_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_generic_action_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_generic_action_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_join_128_by_128% = 0
Function raw__sget_touch_button_join_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_join_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_join_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_join_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_join_64_by_64% = 0
Function raw__sget_touch_button_join_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_join_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_join_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_join_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_leave_128_by_128% = 0
Function raw__sget_touch_button_leave_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_leave_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_leave_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_leave_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_leave_64_by_64% = 0
Function raw__sget_touch_button_leave_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_leave_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_leave_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_leave_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_login_128_by_128% = 0
Function raw__sget_touch_button_login_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_login_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_login_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_login_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_login_64_by_64% = 0
Function raw__sget_touch_button_login_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_login_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_login_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_login_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_next_128_by_128% = 0
Function raw__sget_touch_button_next_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_next_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_next_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_next_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_next_64_by_64% = 0
Function raw__sget_touch_button_next_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_next_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_next_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_next_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_refresh_128_by_128% = 0
Function raw__sget_touch_button_refresh_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_refresh_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_refresh_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_refresh_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_refresh_64_by_64% = 0
Function raw__sget_touch_button_refresh_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_refresh_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_refresh_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_refresh_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_start_128_by_128% = 0
Function raw__sget_touch_button_start_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_start_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_start_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_start_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_start_64_by_64% = 0
Function raw__sget_touch_button_start_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_start_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_start_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_start_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_add_local_player_128_by_128% = 0
Function raw__sget_touch_button_add_local_player_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_add_local_player_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_add_local_player_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_add_local_player_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_add_local_player_64_by_64% = 0
Function raw__sget_touch_button_add_local_player_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_add_local_player_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_add_local_player_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_add_local_player_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_strafe_left_arrow_128_by_128% = 0
Function raw__sget_touch_button_strafe_left_arrow_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_strafe_left_arrow_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_strafe_left_arrow_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_strafe_left_arrow_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_strafe_left_arrow_64_by_64% = 0
Function raw__sget_touch_button_strafe_left_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_strafe_left_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_strafe_left_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_strafe_left_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_strafe_right_arrow_128_by_128% = 0
Function raw__sget_touch_button_strafe_right_arrow_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_strafe_right_arrow_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_strafe_right_arrow_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_strafe_right_arrow_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_strafe_right_arrow_64_by_64% = 0
Function raw__sget_touch_button_strafe_right_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_strafe_right_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_strafe_right_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_strafe_right_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_turn_left_arrow_128_by_128% = 0
Function raw__sget_touch_button_turn_left_arrow_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_turn_left_arrow_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_turn_left_arrow_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_turn_left_arrow_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_turn_left_arrow_64_by_64% = 0
Function raw__sget_touch_button_turn_left_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_turn_left_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_turn_left_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_turn_left_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_turn_right_arrow_128_by_128% = 0
Function raw__sget_touch_button_turn_right_arrow_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_turn_right_arrow_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_turn_right_arrow_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_turn_right_arrow_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_turn_right_arrow_64_by_64% = 0
Function raw__sget_touch_button_turn_right_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_turn_right_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_turn_right_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_turn_right_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_up_arrow_128_by_128% = 0
Function raw__sget_touch_button_up_arrow_128_by_128%()
    raw__clinit()
    Return raw__sv_touch_button_up_arrow_128_by_128
    Return 0
End Function
Function raw__sset_touch_button_up_arrow_128_by_128%(v%)
    raw__clinit()
    raw__sv_touch_button_up_arrow_128_by_128 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_up_arrow_64_by_64% = 0
Function raw__sget_touch_button_up_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_up_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_up_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_up_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Global raw__sv_touch_button_generic_action_arrow_64_by_64% = 0
Function raw__sget_touch_button_generic_action_arrow_64_by_64%()
    raw__clinit()
    Return raw__sv_touch_button_generic_action_arrow_64_by_64
    Return 0
End Function
Function raw__sset_touch_button_generic_action_arrow_64_by_64%(v%)
    raw__clinit()
    raw__sv_touch_button_generic_action_arrow_64_by_64 = v
    Return v
    Return 0
End Function
Function raw__clinit%()
    If (raw__sinit <> 0) Then
        Return 0
    EndIf
    raw__sinit = 1
    Object__clinit()
    raw__sv_error = 2130968576
    raw__sv_licenseinitdata = 2130968577
    raw__sv_partner = 2130968578
    raw__sv_select = 2130968579
    raw__sv_test = 2130968580
    raw__sv_testgamedemo_wait_256_by_256 = 2130968581
    raw__sv_ouya_a = 2130968594
    raw__sv_ouya_key = 2130968595
    raw__sv_ouya_o = 2130968596
    raw__sv_ouya_u = 2130968597
    raw__sv_ouya_y = 2130968598
    raw__sv_touch_button_128_by_128 = 2130968614
    raw__sv_touch_button_64_by_64 = 2130968615
    raw__sv_touch_button_create_128_by_128 = 2130968616
    raw__sv_touch_button_create_64_by_64 = 2130968617
    raw__sv_touch_button_down_arrow_128_by_128 = 2130968618
    raw__sv_touch_button_down_arrow_64_by_64 = 2130968619
    raw__sv_touch_button_generic_action_128_by_128 = 2130968620
    raw__sv_touch_button_generic_action_64_by_64 = 2130968621
    raw__sv_touch_button_join_128_by_128 = 2130968622
    raw__sv_touch_button_join_64_by_64 = 2130968623
    raw__sv_touch_button_leave_128_by_128 = 2130968624
    raw__sv_touch_button_leave_64_by_64 = 2130968625
    raw__sv_touch_button_login_128_by_128 = 2130968626
    raw__sv_touch_button_login_64_by_64 = 2130968627
    raw__sv_touch_button_next_128_by_128 = 2130968628
    raw__sv_touch_button_next_64_by_64 = 2130968629
    raw__sv_touch_button_refresh_128_by_128 = 2130968630
    raw__sv_touch_button_refresh_64_by_64 = 2130968631
    raw__sv_touch_button_start_128_by_128 = 2130968632
    raw__sv_touch_button_start_64_by_64 = 2130968633
    raw__sv_touch_button_add_local_player_128_by_128 = 2130968632
    raw__sv_touch_button_add_local_player_64_by_64 = 2130968633
    raw__sv_touch_button_strafe_left_arrow_128_by_128 = 2130968634
    raw__sv_touch_button_strafe_left_arrow_64_by_64 = 2130968635
    raw__sv_touch_button_strafe_right_arrow_128_by_128 = 2130968636
    raw__sv_touch_button_strafe_right_arrow_64_by_64 = 2130968637
    raw__sv_touch_button_turn_left_arrow_128_by_128 = 2130968638
    raw__sv_touch_button_turn_left_arrow_64_by_64 = 2130968639
    raw__sv_touch_button_turn_right_arrow_128_by_128 = 2130968640
    raw__sv_touch_button_turn_right_arrow_64_by_64 = 2130968641
    raw__sv_touch_button_up_arrow_128_by_128 = 2130968642
    raw__sv_touch_button_up_arrow_64_by_64 = 2130968643
    raw__sv_touch_button_generic_action_arrow_64_by_64 = 2130968585
    Return 0
    Return 0
End Function
Function raw__initFields%(this%)
    Return 0
    Return 0
End Function
Function raw__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return raw__initFields(this)
    Return 0
End Function
Function raw__new_0%()
    Local this%
    raw__clinit()
    this = jnew(jcid_raw, jsize_raw)
    raw__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass string extends Object
; jouter string R
Global string__sinit% = 0
Global string__sv_progressbar_in_title_string% = 0
Function string__sget_progressbar_in_title_string%()
    string__clinit()
    Return string__sv_progressbar_in_title_string
    Return 0
End Function
Function string__sset_progressbar_in_title_string%(v%)
    string__clinit()
    string__sv_progressbar_in_title_string = v
    Return v
    Return 0
End Function
Global string__sv_testgamedemo_app_name% = 0
Function string__sget_testgamedemo_app_name%()
    string__clinit()
    Return string__sv_testgamedemo_app_name
    Return 0
End Function
Function string__sset_testgamedemo_app_name%(v%)
    string__clinit()
    string__sv_testgamedemo_app_name = v
    Return v
    Return 0
End Function
Function string__clinit%()
    If (string__sinit <> 0) Then
        Return 0
    EndIf
    string__sinit = 1
    Object__clinit()
    string__sv_progressbar_in_title_string = 2131034113
    string__sv_testgamedemo_app_name = 2131034112
    Return 0
    Return 0
End Function
Function string__initFields%(this%)
    Return 0
    Return 0
End Function
Function string__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return string__initFields(this)
    Return 0
End Function
Function string__new_0%()
    Local this%
    string__clinit()
    this = jnew(jcid_string, jsize_string)
    string__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

