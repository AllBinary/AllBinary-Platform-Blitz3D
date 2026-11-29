; jpackage org.allbinary.game.ag.layer.hud.basic.notification
; jclass NoGameNotificationHudSingleton extends Object
; jfield NoGameNotificationHudSingleton logUtil gameNotificationHud
Global NoGameNotificationHudSingleton__sinit% = 0
Global NoGameNotificationHudSingleton__sv_instance% = 0
Function NoGameNotificationHudSingleton__sget_instance%()
    NoGameNotificationHudSingleton__clinit()
    Return NoGameNotificationHudSingleton__sv_instance
    Return 0
End Function
Function NoGameNotificationHudSingleton__sset_instance%(v%)
    NoGameNotificationHudSingleton__clinit()
    NoGameNotificationHudSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function NoGameNotificationHudSingleton__clinit%()
    If (NoGameNotificationHudSingleton__sinit <> 0) Then
        Return 0
    EndIf
    NoGameNotificationHudSingleton__sinit = 1
    Object__clinit()
    NoGameNotificationHudSingleton__sv_instance = NoGameNotificationHudSingleton__new_0()
    Return 0
    Return 0
End Function
Function NoGameNotificationHudSingleton__initFields%(this%)
    NoGameNotificationHudSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoGameNotificationHudSingleton__uset_gameNotificationHud(this, GameNotificationHud__sget_NULL_GAME_NOTIFICATION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoGameNotificationHudSingleton__s_getInstance_0%()
    NoGameNotificationHudSingleton__clinit()
    Return NoGameNotificationHudSingleton__sget_instance()
    Return 0
    Return 0
End Function
Function NoGameNotificationHudSingleton__init_0%(this%)
    Local l_basicHudFactory%, jt_0%, l_e%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoGameNotificationHudSingleton__initFields(this)
    Repeat
        l_basicHudFactory = BasicHudFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        NoGameNotificationHudSingleton__uset_gameNotificationHud(this, NoGameGameNotificationHud__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(NoGameNotificationHudSingleton__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoGameNotificationHudSingleton__new_0%()
    Local this%
    NoGameNotificationHudSingleton__clinit()
    this = jnew(jcid_NoGameNotificationHudSingleton, jsize_NoGameNotificationHudSingleton)
    NoGameNotificationHudSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoGameNotificationHudSingleton__m_getGameNotificationHud_0%(this%)
    Return NoGameNotificationHudSingleton__uget_gameNotificationHud(this)
    Return 0
    Return 0
End Function

