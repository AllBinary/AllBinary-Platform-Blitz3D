; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointRunnableSelectedLogHelper extends WaypointRunnableLogHelper
; jfield WaypointRunnableSelectedLogHelper logUtil commonStrings
Global WaypointRunnableSelectedLogHelper__sinit% = 0
Global WaypointRunnableSelectedLogHelper__sv_instanceC% = 0
Function WaypointRunnableSelectedLogHelper__sget_instanceC%()
    WaypointRunnableSelectedLogHelper__clinit()
    Return WaypointRunnableSelectedLogHelper__sv_instanceC
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__sset_instanceC%(v%)
    WaypointRunnableSelectedLogHelper__clinit()
    WaypointRunnableSelectedLogHelper__sv_instanceC = v
    Return v
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__clinit%()
    If (WaypointRunnableSelectedLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    WaypointRunnableSelectedLogHelper__sinit = 1
    WaypointRunnableLogHelper__clinit()
    WaypointRunnableSelectedLogHelper__sv_instanceC = WaypointRunnableSelectedLogHelper__new_0()
    Return 0
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__initFields%(this%)
    WaypointRunnableSelectedLogHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRunnableSelectedLogHelper__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__init_0%(this%)
    WaypointRunnableLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointRunnableSelectedLogHelper__initFields(this)
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__new_0%()
    Local this%
    WaypointRunnableSelectedLogHelper__clinit()
    this = jnew(jcid_WaypointRunnableSelectedLogHelper, jsize_WaypointRunnableSelectedLogHelper)
    WaypointRunnableSelectedLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__s_getInstance_0%()
    WaypointRunnableSelectedLogHelper__clinit()
    Return WaypointRunnableSelectedLogHelper__sget_instanceC()
    Return 0
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__m_start_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    jm_putF_3__hSOS(WaypointRunnableSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_pathFindingLayerInterface)), jgetf_START_RUNNABLE(WaypointRunnableSelectedLogHelper__uget_commonStrings(this)))), this, jgetf_RUN(WaypointRunnableSelectedLogHelper__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRunnableSelectedLogHelper__m_end_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    jm_putF_3__hSOS(WaypointRunnableSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_pathFindingLayerInterface)), jgetf_END_RUNNABLE(WaypointRunnableSelectedLogHelper__uget_commonStrings(this)))), this, jgetf_RUN(WaypointRunnableSelectedLogHelper__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

