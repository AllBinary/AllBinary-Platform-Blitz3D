; jpackage org.allbinary.content
; jclass NotificationUtil extends Object
; jfield NotificationUtil notificationManager
Global NotificationUtil__sinit% = 0
Global NotificationUtil__sv_SINGLETON% = 0
Function NotificationUtil__sget_SINGLETON%()
    NotificationUtil__clinit()
    Return NotificationUtil__sv_SINGLETON
    Return 0
End Function
Function NotificationUtil__sset_SINGLETON%(v%)
    NotificationUtil__clinit()
    NotificationUtil__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NotificationUtil__clinit%()
    If (NotificationUtil__sinit <> 0) Then
        Return 0
    EndIf
    NotificationUtil__sinit = 1
    Object__clinit()
    NotificationUtil__sv_SINGLETON = NotificationUtil__new_0()
    Return 0
    Return 0
End Function
Function NotificationUtil__initFields%(this%)
    NotificationUtil__uset_notificationManager(this, jm_getSystemService_1__hU(jm_getContext_0(ResourceUtil__s_getInstance_0()), Context__sget_NOTIFICATION_SERVICE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NotificationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NotificationUtil__initFields(this)
    Return 0
End Function
Function NotificationUtil__new_0%()
    Local this%
    NotificationUtil__clinit()
    this = jnew(jcid_NotificationUtil, jsize_NotificationUtil)
    NotificationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NotificationUtil__s_getInstance_0%()
    NotificationUtil__clinit()
    Return NotificationUtil__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NotificationUtil__m_notify_3__pOSS%(this%, p_command%, p_resource%, p_message%)
    Local l_command%, l_resource%, l_message%, l_context%, l_intent%, l_integer%, l_notification%
    Local l_pendingIntent%
    l_command = p_command
    l_resource = p_resource
    l_message = p_message
    l_context = jm_getContext_0(ResourceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_intent = jm_getIntent_1__hO(CommandUriAction__s_getInstance_0(), l_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_integer = jm_getResourceId_1__hS(ResourceUtil__s_getInstance_0(), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_notification = Notification__new_3(jm_intValue_0(l_integer), l_message, System__s_currentTimeMillis_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pendingIntent = PendingIntent__s_getActivity_4__hOIOI(l_context, 0, l_intent, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLatestEventInfo_4__hOSSO(l_notification, l_context, jm_getLabel_0(l_command), l_message, l_pendingIntent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_notify_2__hIO(NotificationUtil__uget_notificationManager(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), l_command), l_notification)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

