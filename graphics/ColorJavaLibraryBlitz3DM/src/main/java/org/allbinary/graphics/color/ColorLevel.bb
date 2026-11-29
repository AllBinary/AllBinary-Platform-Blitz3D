; jpackage org.allbinary.graphics.color
; jclass ColorLevel extends Object
Global ColorLevel__sinit% = 0
Global ColorLevel__sv_COLOR_MASK% = 0
Function ColorLevel__sget_COLOR_MASK%()
    ColorLevel__clinit()
    Return ColorLevel__sv_COLOR_MASK
    Return 0
End Function
Function ColorLevel__sset_COLOR_MASK%(v%)
    ColorLevel__clinit()
    ColorLevel__sv_COLOR_MASK = v
    Return v
    Return 0
End Function
Global ColorLevel__sv_MIN% = 0
Function ColorLevel__sget_MIN%()
    ColorLevel__clinit()
    Return ColorLevel__sv_MIN
    Return 0
End Function
Function ColorLevel__sset_MIN%(v%)
    ColorLevel__clinit()
    ColorLevel__sv_MIN = v
    Return v
    Return 0
End Function
Global ColorLevel__sv_AVG% = 0
Function ColorLevel__sget_AVG%()
    ColorLevel__clinit()
    Return ColorLevel__sv_AVG
    Return 0
End Function
Function ColorLevel__sset_AVG%(v%)
    ColorLevel__clinit()
    ColorLevel__sv_AVG = v
    Return v
    Return 0
End Function
Global ColorLevel__sv_LIGHT% = 0
Function ColorLevel__sget_LIGHT%()
    ColorLevel__clinit()
    Return ColorLevel__sv_LIGHT
    Return 0
End Function
Function ColorLevel__sset_LIGHT%(v%)
    ColorLevel__clinit()
    ColorLevel__sv_LIGHT = v
    Return v
    Return 0
End Function
Global ColorLevel__sv_HIGH% = 0
Function ColorLevel__sget_HIGH%()
    ColorLevel__clinit()
    Return ColorLevel__sv_HIGH
    Return 0
End Function
Function ColorLevel__sset_HIGH%(v%)
    ColorLevel__clinit()
    ColorLevel__sv_HIGH = v
    Return v
    Return 0
End Function
Function ColorLevel__clinit%()
    If (ColorLevel__sinit <> 0) Then
        Return 0
    EndIf
    ColorLevel__sinit = 1
    Object__clinit()
    ColorLevel__sv_COLOR_MASK = 16777215
    ColorLevel__sv_MIN = 68
    ColorLevel__sv_AVG = 119
    ColorLevel__sv_LIGHT = 170
    ColorLevel__sv_HIGH = 238
    Return 0
    Return 0
End Function
Function ColorLevel__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorLevel__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorLevel__initFields(this)
    Return 0
    Return 0
End Function
Function ColorLevel__new_0%()
    Local this%
    ColorLevel__clinit()
    this = jnew(jcid_ColorLevel, jsize_ColorLevel)
    ColorLevel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

