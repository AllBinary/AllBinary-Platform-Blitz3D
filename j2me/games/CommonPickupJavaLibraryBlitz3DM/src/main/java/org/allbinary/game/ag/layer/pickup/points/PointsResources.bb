; jpackage org.allbinary.game.ag.layer.pickup.points
; jclass PointsResources extends Object
; jfield PointsResources RESOURCE RESOURCE_2 RESOURCE_3 RESOURCE_4
Global PointsResources__sinit% = 0
Global PointsResources__sv_SINGLETON% = 0
Function PointsResources__sget_SINGLETON%()
    PointsResources__clinit()
    Return PointsResources__sv_SINGLETON
    Return 0
End Function
Function PointsResources__sset_SINGLETON%(v%)
    PointsResources__clinit()
    PointsResources__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PointsResources__clinit%()
    If (PointsResources__sinit <> 0) Then
        Return 0
    EndIf
    PointsResources__sinit = 1
    Object__clinit()
    PointsResources__sv_SINGLETON = PointsResources__new_0()
    Return 0
    Return 0
End Function
Function PointsResources__initFields%(this%)
    PointsResources__uset_RESOURCE(this, jr_str(jls_3810cf6ecae832cb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsResources__uset_RESOURCE_2(this, jr_str(jls_1f94efed5819548b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsResources__uset_RESOURCE_3(this, jr_str(jls_cf3ce0e92f3aadf3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsResources__uset_RESOURCE_4(this, jr_str(jls_a745e497c98d75ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PointsResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsResources__initFields(this)
    Return 0
    Return 0
End Function
Function PointsResources__new_0%()
    Local this%
    PointsResources__clinit()
    this = jnew(jcid_PointsResources, jsize_PointsResources)
    PointsResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsResources__s_getInstance_0%()
    PointsResources__clinit()
    Return PointsResources__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_1f94efed5819548b "points_2_drop_20_by_20.png"
; jstr jls_3810cf6ecae832cb "points_drop_20_by_20.png"
; jstr jls_a745e497c98d75ed "points_4_drop_20_by_20.png"
; jstr jls_cf3ce0e92f3aadf3 "points_3_drop_20_by_20.png"

