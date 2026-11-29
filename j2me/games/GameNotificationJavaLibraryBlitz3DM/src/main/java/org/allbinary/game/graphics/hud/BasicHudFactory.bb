; jpackage org.allbinary.game.graphics.hud
; jclass BasicHudFactory extends Object
; jfield BasicHudFactory DIRECTION_EXCEPTION VERTICAL HORIZONTAL BOTTOMLEFT BOTTOMRIGHT TOPLEFT TOPRIGHT BOTTOMCENTER TOPCENTER ABSOLUTE
Global BasicHudFactory__sinit% = 0
Global BasicHudFactory__sv_instance% = 0
Function BasicHudFactory__sget_instance%()
    BasicHudFactory__clinit()
    Return BasicHudFactory__sv_instance
    Return 0
End Function
Function BasicHudFactory__sset_instance%(v%)
    BasicHudFactory__clinit()
    BasicHudFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicHudFactory__clinit%()
    If (BasicHudFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__sinit = 1
    Object__clinit()
    BasicHudFactory__sv_instance = BasicHudFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicHudFactory__initFields%(this%)
    BasicHudFactory__uset_DIRECTION_EXCEPTION(this, jr_str(jls_8d53a6827a56cb57))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_VERTICAL(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_HORIZONTAL(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_BOTTOMLEFT(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_BOTTOMRIGHT(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_TOPLEFT(this, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_TOPRIGHT(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_BOTTOMCENTER(this, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_TOPCENTER(this, 5)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__uset_ABSOLUTE(this, 6)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHudFactory__s_getInstance_0%()
    BasicHudFactory__clinit()
    Return BasicHudFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicHudFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHudFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicHudFactory__new_0%()
    Local this%
    BasicHudFactory__clinit()
    this = jnew(jcid_BasicHudFactory, jsize_BasicHudFactory)
    BasicHudFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8d53a6827a56cb57 "Only Horizontal Direction is Allowed Currently"

