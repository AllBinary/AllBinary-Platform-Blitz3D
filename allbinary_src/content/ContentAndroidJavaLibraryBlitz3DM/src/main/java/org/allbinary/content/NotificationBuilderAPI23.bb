; jpackage org.allbinary.content
; jclass NotificationBuilderAPI23 extends NotificationBuilder
Global NotificationBuilderAPI23__sinit% = 0
Function NotificationBuilderAPI23__clinit%()
    If (NotificationBuilderAPI23__sinit <> 0) Then
        Return 0
    EndIf
    NotificationBuilderAPI23__sinit = 1
    NotificationBuilder__clinit()
    Return 0
    Return 0
End Function
Function NotificationBuilderAPI23__initFields%(this%)
    Return 0
    Return 0
End Function
Function NotificationBuilderAPI23__init_0%(this%)
    NotificationBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NotificationBuilderAPI23__initFields(this)
    Return 0
End Function
Function NotificationBuilderAPI23__new_0%()
    Local this%
    NotificationBuilderAPI23__clinit()
    this = jnew(jcid_NotificationBuilderAPI23, jsize_NotificationBuilderAPI23)
    NotificationBuilderAPI23__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NotificationBuilderAPI23__m_build_5__pOOSOO%(this%, p_context%, p_command%, p_message%, p_integer%, p_pendingIntent%)
    Local l_context%, l_command%, l_message%, l_integer%, l_pendingIntent%, l_notification%
    l_context = p_context
    l_command = p_command
    l_message = p_message
    l_integer = p_integer
    l_pendingIntent = p_pendingIntent
    l_notification = jm_build_0(jm_setContentIntent_1__hO(jm_setContentText_1__hS(jm_setContentTitle_1__hS(jm_setWhen_1__hL(jm_setTicker_1__hS(jm_setSmallIcon_1__hI(Builder__new_1(l_context), jm_intValue_0(l_integer)), l_message), System__s_currentTimeMillis_0()), jm_getLabel_0(l_command)), l_message), l_pendingIntent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_notification
    Return 0
    Return 0
End Function

