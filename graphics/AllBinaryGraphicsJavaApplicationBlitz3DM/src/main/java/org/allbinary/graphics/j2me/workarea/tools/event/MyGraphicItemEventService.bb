; jpackage org.allbinary.graphics.j2me.workarea.tools.event
; jclass MyGraphicItemEventService extends Object
Global MyGraphicItemEventService__sinit% = 0
Global MyGraphicItemEventService__sv_listenerList% = 0
Function MyGraphicItemEventService__sget_listenerList%()
    MyGraphicItemEventService__clinit()
    Return MyGraphicItemEventService__sv_listenerList
    Return 0
End Function
Function MyGraphicItemEventService__sset_listenerList%(v%)
    MyGraphicItemEventService__clinit()
    MyGraphicItemEventService__sv_listenerList = v
    Return v
    Return 0
End Function
Global MyGraphicItemEventService__sv_DELETE% = 0
Function MyGraphicItemEventService__sget_DELETE%()
    MyGraphicItemEventService__clinit()
    Return MyGraphicItemEventService__sv_DELETE
    Return 0
End Function
Function MyGraphicItemEventService__sset_DELETE%(v%)
    MyGraphicItemEventService__clinit()
    MyGraphicItemEventService__sv_DELETE = v
    Return v
    Return 0
End Function
Global MyGraphicItemEventService__sv_DESELECT% = 0
Function MyGraphicItemEventService__sget_DESELECT%()
    MyGraphicItemEventService__clinit()
    Return MyGraphicItemEventService__sv_DESELECT
    Return 0
End Function
Function MyGraphicItemEventService__sset_DESELECT%(v%)
    MyGraphicItemEventService__clinit()
    MyGraphicItemEventService__sv_DESELECT = v
    Return v
    Return 0
End Function
Global MyGraphicItemEventService__sv_SELECT% = 0
Function MyGraphicItemEventService__sget_SELECT%()
    MyGraphicItemEventService__clinit()
    Return MyGraphicItemEventService__sv_SELECT
    Return 0
End Function
Function MyGraphicItemEventService__sset_SELECT%(v%)
    MyGraphicItemEventService__clinit()
    MyGraphicItemEventService__sv_SELECT = v
    Return v
    Return 0
End Function
Global MyGraphicItemEventService__sv_DUPLICATE% = 0
Function MyGraphicItemEventService__sget_DUPLICATE%()
    MyGraphicItemEventService__clinit()
    Return MyGraphicItemEventService__sv_DUPLICATE
    Return 0
End Function
Function MyGraphicItemEventService__sset_DUPLICATE%(v%)
    MyGraphicItemEventService__clinit()
    MyGraphicItemEventService__sv_DUPLICATE = v
    Return v
    Return 0
End Function
Global MyGraphicItemEventService__sv_ROTATE% = 0
Function MyGraphicItemEventService__sget_ROTATE%()
    MyGraphicItemEventService__clinit()
    Return MyGraphicItemEventService__sv_ROTATE
    Return 0
End Function
Function MyGraphicItemEventService__sset_ROTATE%(v%)
    MyGraphicItemEventService__clinit()
    MyGraphicItemEventService__sv_ROTATE = v
    Return v
    Return 0
End Function
Function MyGraphicItemEventService__clinit%()
    If (MyGraphicItemEventService__sinit <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventService__sinit = 1
    Object__clinit()
    MyGraphicItemEventService__sv_listenerList = EventListenerList__new_0()
    MyGraphicItemEventService__sv_DELETE = jr_str(jls_099af53f601532db)
    MyGraphicItemEventService__sv_DESELECT = jr_str(jls_d474b697a56a8f9b)
    MyGraphicItemEventService__sv_SELECT = jr_str(jls_99938282f0407185)
    MyGraphicItemEventService__sv_DUPLICATE = jr_str(jls_24f1b0a79473250c)
    MyGraphicItemEventService__sv_ROTATE = jr_str(jls_6f8c8a49f740bca5)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventService__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventService__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventService__initFields(this)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventService__new_0%()
    Local this%
    MyGraphicItemEventService__clinit()
    this = jnew(jcid_MyGraphicItemEventService, jsize_MyGraphicItemEventService)
    MyGraphicItemEventService__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyGraphicItemEventService__s_addListener_1__pO%(p_listener%)
    Local l_listener%
    MyGraphicItemEventService__clinit()
    l_listener = p_listener
    jm_add_2__hOO(MyGraphicItemEventService__sget_listenerList(), jr_classNameOf(l_listener), l_listener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyGraphicItemEventService__s_removeListener_1__pO%(p_listener%)
    Local l_listener%
    MyGraphicItemEventService__clinit()
    l_listener = p_listener
    jm_remove_2__hOO(MyGraphicItemEventService__sget_listenerList(), jr_classNameOf(l_listener), l_listener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyGraphicItemEventService__s_fire_1__pO%(p_evt%)
    Local l_evt%, l_listeners%, l_i%, jfirst_N67172%
    MyGraphicItemEventService__clinit()
    l_evt = p_evt
    l_listeners = jm_getListenerList_0(MyGraphicItemEventService__uget_listenerList(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N67172 = 1
    Repeat
        If (Not jfirst_N67172) Then
            l_i = (l_i + 2)
        EndIf
        jfirst_N67172 = 0
        If (Not (l_i < jr_alen(l_listeners))) Then
            Exit
        EndIf
        If (jr_aget(l_listeners, l_i) = jr_classNameOf(jr_aget(l_listeners, (l_i + 1)))) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyGraphicItemEventService__sget_SELECT()) = 0) Then
                jm_highlight_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyGraphicItemEventService__sget_DESELECT()) = 0) Then
                jm_deselect_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyGraphicItemEventService__sget_DELETE()) = 0) Then
                jm_delete_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyGraphicItemEventService__sget_DUPLICATE()) = 0) Then
                jm_duplicate_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(l_evt), MyGraphicItemEventService__sget_ROTATE()) = 0) Then
                jm_rotate_1__hO((jr_aget(l_listeners, (l_i + 1))), l_evt)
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
; jstr jls_d474b697a56a8f9b "deselect"

