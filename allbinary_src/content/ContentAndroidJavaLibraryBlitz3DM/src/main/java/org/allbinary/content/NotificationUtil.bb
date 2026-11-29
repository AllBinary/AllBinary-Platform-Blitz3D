; jpackage org.allbinary.content
; jclass NotificationUtil extends Object
; jfield NotificationUtil logUtil notificationManager notificationBuilder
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
    NotificationUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NotificationUtil__uset_notificationManager(this, jm_getSystemService_1__hU(jm_getContext_0(ResourceUtil__s_getInstance_0()), Context__sget_NOTIFICATION_SERVICE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NotificationUtil__s_getInstance_0%()
    NotificationUtil__clinit()
    Return NotificationUtil__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NotificationUtil__init_0%(this%)
    Local l_SDK_VERSION%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NotificationUtil__initFields(this)
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION > 22) Then
        NotificationUtil__uset_notificationBuilder(this, NotificationBuilderAPI23__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        NotificationUtil__uset_notificationBuilder(this, NotificationBuilder__sget_NULL_NOTIFICATION_BUILDER())
    EndIf
    Return 0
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
Function NotificationUtil__m_notify_3__pOSS%(this%, p_command%, p_resource%, p_message%)
    Local l_command%, l_resource%, l_message%, l_context%, l_intent%, l_integer%, l_FLAG_IMMUTABLE%
    Local l_SDK_VERSION%, jt_0%, jt_1%, jt_2%, l_pendingIntent%, l_commonStrings%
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
    l_FLAG_IMMUTABLE = jishl(1, 26)
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_context
    jt_2 = l_intent
    If (l_SDK_VERSION > 22) Then
        jt_0 = l_FLAG_IMMUTABLE
    Else
        jt_0 = 0
    EndIf
    l_pendingIntent = PendingIntent__s_getActivity_4__hOIOI(jt_1, 0, jt_2, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (NotificationUtil__uget_notificationBuilder(this) = 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(NotificationUtil__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_NOT_IMPLEMENTED(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jm_build_5__hOOSOO(NotificationUtil__uget_notificationBuilder(this), l_context, l_command, l_message, l_integer, l_pendingIntent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

