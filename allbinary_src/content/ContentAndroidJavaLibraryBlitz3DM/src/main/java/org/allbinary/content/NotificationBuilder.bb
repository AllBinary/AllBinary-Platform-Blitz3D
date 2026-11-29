; jpackage org.allbinary.content
; jclass NotificationBuilder extends Object
Global NotificationBuilder__sinit% = 0
Global NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER% = 0
Function NotificationBuilder__sget_NULL_NOTIFICATION_BUILDER%()
    NotificationBuilder__clinit()
    Return NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER
    Return 0
End Function
Function NotificationBuilder__sset_NULL_NOTIFICATION_BUILDER%(v%)
    NotificationBuilder__clinit()
    NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER = v
    Return v
    Return 0
End Function
Function NotificationBuilder__clinit%()
    If (NotificationBuilder__sinit <> 0) Then
        Return 0
    EndIf
    NotificationBuilder__sinit = 1
    Object__clinit()
    NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER = NotificationBuilder__new_0()
    Return 0
    Return 0
End Function
Function NotificationBuilder__initFields%(this%)
    Return 0
    Return 0
End Function
Function NotificationBuilder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NotificationBuilder__initFields(this)
    Return 0
End Function
Function NotificationBuilder__new_0%()
    Local this%
    NotificationBuilder__clinit()
    this = jnew(jcid_NotificationBuilder, jsize_NotificationBuilder)
    NotificationBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NotificationBuilder__m_build_5__pOOSOO%(this%, p_context%, p_command%, p_message%, p_integer%, p_pendingIntent%)
    Local l_context%, l_command%, l_message%, l_integer%, l_pendingIntent%
    l_context = p_context
    l_command = p_command
    l_message = p_message
    l_integer = p_integer
    l_pendingIntent = p_pendingIntent
    Return NullParcelable__sget_NULL_PARCELABLE()
    Return 0
    Return 0
End Function

