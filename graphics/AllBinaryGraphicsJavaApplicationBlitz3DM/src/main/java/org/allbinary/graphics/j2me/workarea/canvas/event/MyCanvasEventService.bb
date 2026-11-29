; jpackage org.allbinary.graphics.j2me.workarea.canvas.event
; jclass MyCanvasEventService extends Object
Global MyCanvasEventService__sinit% = 0
Global MyCanvasEventService__sv_listenerList% = 0
Function MyCanvasEventService__sget_listenerList%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_listenerList
    Return 0
End Function
Function MyCanvasEventService__sset_listenerList%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_listenerList = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_DELETE% = 0
Function MyCanvasEventService__sget_DELETE%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_DELETE
    Return 0
End Function
Function MyCanvasEventService__sset_DELETE%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_DELETE = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_DUPLICATE% = 0
Function MyCanvasEventService__sget_DUPLICATE%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_DUPLICATE
    Return 0
End Function
Function MyCanvasEventService__sset_DUPLICATE%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_DUPLICATE = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_SELECT% = 0
Function MyCanvasEventService__sget_SELECT%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_SELECT
    Return 0
End Function
Function MyCanvasEventService__sset_SELECT%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_SELECT = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_ROTATE% = 0
Function MyCanvasEventService__sget_ROTATE%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_ROTATE
    Return 0
End Function
Function MyCanvasEventService__sset_ROTATE%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_ROTATE = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_EXPLODE% = 0
Function MyCanvasEventService__sget_EXPLODE%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_EXPLODE
    Return 0
End Function
Function MyCanvasEventService__sset_EXPLODE%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_EXPLODE = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_AUTOEXPLODE% = 0
Function MyCanvasEventService__sget_AUTOEXPLODE%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_AUTOEXPLODE
    Return 0
End Function
Function MyCanvasEventService__sset_AUTOEXPLODE%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_AUTOEXPLODE = v
    Return v
    Return 0
End Function
Global MyCanvasEventService__sv_CENTER% = 0
Function MyCanvasEventService__sget_CENTER%()
    MyCanvasEventService__clinit()
    Return MyCanvasEventService__sv_CENTER
    Return 0
End Function
Function MyCanvasEventService__sset_CENTER%(v%)
    MyCanvasEventService__clinit()
    MyCanvasEventService__sv_CENTER = v
    Return v
    Return 0
End Function
Function MyCanvasEventService__clinit%()
    If (MyCanvasEventService__sinit <> 0) Then
        Return 0
    EndIf
    MyCanvasEventService__sinit = 1
    Object__clinit()
    MyCanvasEventService__sv_listenerList = EventListenerList__new_0()
    MyCanvasEventService__sv_DELETE = jr_str(jls_099af53f601532db)
    MyCanvasEventService__sv_DUPLICATE = jr_str(jls_24f1b0a79473250c)
    MyCanvasEventService__sv_SELECT = jr_str(jls_99938282f0407185)
    MyCanvasEventService__sv_ROTATE = jr_str(jls_6f8c8a49f740bca5)
    MyCanvasEventService__sv_EXPLODE = jr_str(jls_f821b5159d85278d)
    MyCanvasEventService__sv_AUTOEXPLODE = jr_str(jls_f24dc146e8b2abb5)
    MyCanvasEventService__sv_CENTER = jr_str(jls_adb115059e28d960)
    Return 0
    Return 0
End Function
Function MyCanvasEventService__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyCanvasEventService__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvasEventService__initFields(this)
    Return 0
    Return 0
End Function
Function MyCanvasEventService__new_0%()
    Local this%
    MyCanvasEventService__clinit()
    this = jnew(jcid_MyCanvasEventService, jsize_MyCanvasEventService)
    MyCanvasEventService__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyCanvasEventService__s_addListener_1__pO%(p_listener%)
    Local l_listener%
    MyCanvasEventService__clinit()
    l_listener = p_listener
    jm_add_2__hOO(MyCanvasEventService__sget_listenerList(), jr_classNameOf(l_listener), l_listener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvasEventService__s_removeListener_1__pO%(p_listener%)
    Local l_listener%
    MyCanvasEventService__clinit()
    l_listener = p_listener
    jm_remove_2__hOO(MyCanvasEventService__sget_listenerList(), jr_classNameOf(l_listener), l_listener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvasEventService__s_fire_1__pO%(p_evt%)
    Local l_evt%, l_listeners%, l_i%, jfirst_N67262%
    MyCanvasEventService__clinit()
    l_evt = p_evt
    l_listeners = jm_getListenerList_0(MyCanvasEventService__uget_listenerList(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N67262 = 1
    Repeat
        If (Not jfirst_N67262) Then
            l_i = (l_i + 2)
        EndIf
        jfirst_N67262 = 0
        If (Not (l_i < jr_alen(l_listeners))) Then
            Exit
        EndIf
        If (jr_aget(l_listeners, l_i) = jr_classNameOf(jr_aget(l_listeners, (l_i + 1)))) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_DELETE()) = 0) Then
                jm_delete_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_DUPLICATE()) = 0) Then
                jm_duplicate_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_SELECT()) = 0) Then
                jm_select_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_ROTATE()) = 0) Then
                jm_rotate_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_EXPLODE()) = 0) Then
                jm_explode_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_AUTOEXPLODE()) = 0) Then
                jm_autoExplode_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyCanvasEventService__sget_CENTER()) = 0) Then
                jm_center_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_099af53f601532db "delete"
; jstr jls_24f1b0a79473250c "duplicate"
; jstr jls_6f8c8a49f740bca5 "rotate"
; jstr jls_99938282f0407185 "select"
; jstr jls_adb115059e28d960 "center"
; jstr jls_f24dc146e8b2abb5 "autoExplode"
; jstr jls_f821b5159d85278d "explode"

