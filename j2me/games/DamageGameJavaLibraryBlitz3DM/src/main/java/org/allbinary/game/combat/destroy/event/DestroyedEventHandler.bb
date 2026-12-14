; jpackage org.allbinary.game.combat.destroy.event
; jclass DestroyedEventHandler extends BasicEventHandler
; jfield DestroyedEventHandler list
Global DestroyedEventHandler__sinit% = 0
Global DestroyedEventHandler__sv_instance% = 0
Function DestroyedEventHandler__sget_instance%()
    DestroyedEventHandler__clinit()
    Return DestroyedEventHandler__sv_instance
    Return 0
End Function
Function DestroyedEventHandler__sset_instance%(v%)
    DestroyedEventHandler__clinit()
    DestroyedEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function DestroyedEventHandler__clinit%()
    If (DestroyedEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    DestroyedEventHandler__sinit = 1
    BasicEventHandler__clinit()
    DestroyedEventHandler__sv_instance = DestroyedEventHandler__new_0()
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__initFields%(this%)
    DestroyedEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__s_getInstance_0%()
    DestroyedEventHandler__clinit()
    Return DestroyedEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyedEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__new_0%()
    Local this%
    DestroyedEventHandler__clinit()
    this = jnew(jcid_DestroyedEventHandler, jsize_DestroyedEventHandler)
    DestroyedEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyedEventHandler__m_addListener_1__pO%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    If (jm_contains_1__hO__xCollidableDestroyableDamageableLayer(DestroyedEventHandler__uget_list(this), l_collidableDestroyableDamageableLayer) = 0) Then
        jm_add_1__hO__xCollidableDestroyableDamageableLayer(DestroyedEventHandler__uget_list(this), l_collidableDestroyableDamageableLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(DestroyedEventHandler__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(DestroyedEventHandler__uget_list(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N74345%, l_collidableDestroyableDamageableLayer%
    Local jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(DestroyedEventHandler__uget_list(this))
    jfirst_N74345 = 1
    Repeat
        jfirst_N74345 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_collidableDestroyableDamageableLayer = jr_aget(jgetf_objectArray(DestroyedEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onDestroyed_1__hO__xDestroyedEvent(l_collidableDestroyableDamageableLayer, l_eventObject)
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
            jm_put_4__hSOSU(DestroyedEventHandler__uget_logUtil(this), jgetf_EXCEPTION(DestroyedEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_fireEvent_1__hO__xAllBinaryEventObject(this, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_destroyedEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_destroyedEventListenerInterface = l_eventListenerInterface
    jm_onDestroyed_1__hO__xDestroyedEvent(l_destroyedEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

