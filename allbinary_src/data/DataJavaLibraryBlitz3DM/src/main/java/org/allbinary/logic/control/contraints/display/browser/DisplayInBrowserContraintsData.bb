; jpackage org.allbinary.logic.control.contraints.display.browser
; jclass DisplayInBrowserContraintsData extends Object
Global DisplayInBrowserContraintsData__sinit% = 0
Global DisplayInBrowserContraintsData__sv_NAME% = 0
Function DisplayInBrowserContraintsData__sget_NAME%()
    DisplayInBrowserContraintsData__clinit()
    Return DisplayInBrowserContraintsData__sv_NAME
    Return 0
End Function
Function DisplayInBrowserContraintsData__sset_NAME%(v%)
    DisplayInBrowserContraintsData__clinit()
    DisplayInBrowserContraintsData__sv_NAME = v
    Return v
    Return 0
End Function
Global DisplayInBrowserContraintsData__sv_FRAMEABLE% = 0
Function DisplayInBrowserContraintsData__sget_FRAMEABLE%()
    DisplayInBrowserContraintsData__clinit()
    Return DisplayInBrowserContraintsData__sv_FRAMEABLE
    Return 0
End Function
Function DisplayInBrowserContraintsData__sset_FRAMEABLE%(v%)
    DisplayInBrowserContraintsData__clinit()
    DisplayInBrowserContraintsData__sv_FRAMEABLE = v
    Return v
    Return 0
End Function
Global DisplayInBrowserContraintsData__sv_MOUNTABLE% = 0
Function DisplayInBrowserContraintsData__sget_MOUNTABLE%()
    DisplayInBrowserContraintsData__clinit()
    Return DisplayInBrowserContraintsData__sv_MOUNTABLE
    Return 0
End Function
Function DisplayInBrowserContraintsData__sset_MOUNTABLE%(v%)
    DisplayInBrowserContraintsData__clinit()
    DisplayInBrowserContraintsData__sv_MOUNTABLE = v
    Return v
    Return 0
End Function
Global DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE% = 0
Function DisplayInBrowserContraintsData__sget_QUICKFRAMEABLE%()
    DisplayInBrowserContraintsData__clinit()
    Return DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE
    Return 0
End Function
Function DisplayInBrowserContraintsData__sset_QUICKFRAMEABLE%(v%)
    DisplayInBrowserContraintsData__clinit()
    DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE = v
    Return v
    Return 0
End Function
Global DisplayInBrowserContraintsData__sv_MOUNTABLELINK% = 0
Function DisplayInBrowserContraintsData__sget_MOUNTABLELINK%()
    DisplayInBrowserContraintsData__clinit()
    Return DisplayInBrowserContraintsData__sv_MOUNTABLELINK
    Return 0
End Function
Function DisplayInBrowserContraintsData__sset_MOUNTABLELINK%(v%)
    DisplayInBrowserContraintsData__clinit()
    DisplayInBrowserContraintsData__sv_MOUNTABLELINK = v
    Return v
    Return 0
End Function
Function DisplayInBrowserContraintsData__clinit%()
    If (DisplayInBrowserContraintsData__sinit <> 0) Then
        Return 0
    EndIf
    DisplayInBrowserContraintsData__sinit = 1
    Object__clinit()
    DisplayInBrowserContraintsData__sv_NAME = jr_str(jls_de4522b37035b9e7)
    DisplayInBrowserContraintsData__sv_FRAMEABLE = jr_str(jls_e3d56899e5539492)
    DisplayInBrowserContraintsData__sv_MOUNTABLE = jr_str(jls_b02a97ba9a07ed57)
    DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE = jr_str(jls_6c137a8d459a8e15)
    DisplayInBrowserContraintsData__sv_MOUNTABLELINK = jr_str(jls_135d9ce3e8b4cbe0)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraintsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraintsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInBrowserContraintsData__initFields(this)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraintsData__new_0%()
    Local this%
    DisplayInBrowserContraintsData__clinit()
    this = jnew(jcid_DisplayInBrowserContraintsData, jsize_DisplayInBrowserContraintsData)
    DisplayInBrowserContraintsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_135d9ce3e8b4cbe0 "DISPLAYBROWSERCONSTRAINTS_MOUNTABLELINK"
; jstr jls_6c137a8d459a8e15 "DISPLAYBROWSERCONSTRAINTS_QUICKFRAMEABLE"
; jstr jls_b02a97ba9a07ed57 "DISPLAYBROWSERCONSTRAINTS_MOUNTABLE"
; jstr jls_de4522b37035b9e7 "DISPLAYBROWSERCONSTRAINTS_NAME"
; jstr jls_e3d56899e5539492 "DISPLAYBROWSERCONSTRAINTS_FRAMEABLE"

