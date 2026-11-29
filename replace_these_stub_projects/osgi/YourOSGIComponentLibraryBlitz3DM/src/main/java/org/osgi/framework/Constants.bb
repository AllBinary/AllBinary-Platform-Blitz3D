; jpackage org.osgi.framework
; jinterface Constants
Global Constants__sinit% = 0
Global Constants__sv_BUNDLE_SYMBOLICNAME% = 0
Function Constants__sget_BUNDLE_SYMBOLICNAME%()
    Constants__clinit()
    Return Constants__sv_BUNDLE_SYMBOLICNAME
    Return 0
End Function
Function Constants__sset_BUNDLE_SYMBOLICNAME%(v%)
    Constants__clinit()
    Constants__sv_BUNDLE_SYMBOLICNAME = v
    Return v
    Return 0
End Function
Function Constants__clinit%()
    If (Constants__sinit <> 0) Then
        Return 0
    EndIf
    Constants__sinit = 1
    Constants__sv_BUNDLE_SYMBOLICNAME = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

