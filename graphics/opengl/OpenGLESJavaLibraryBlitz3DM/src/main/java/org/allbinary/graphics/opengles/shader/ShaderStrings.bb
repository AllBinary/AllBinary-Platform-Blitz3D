; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderStrings extends Object
; jfield ShaderStrings NO_PROGRAM_HANDLE UNIFORM_BLOCK_HANDLE UNIFORM_HANDLE UNIFORM_ATTRIBUTE_HANDLE
Global ShaderStrings__sinit% = 0
Global ShaderStrings__sv_instance% = 0
Function ShaderStrings__sget_instance%()
    ShaderStrings__clinit()
    Return ShaderStrings__sv_instance
    Return 0
End Function
Function ShaderStrings__sset_instance%(v%)
    ShaderStrings__clinit()
    ShaderStrings__sv_instance = v
    Return v
    Return 0
End Function
Function ShaderStrings__clinit%()
    If (ShaderStrings__sinit <> 0) Then
        Return 0
    EndIf
    ShaderStrings__sinit = 1
    Object__clinit()
    ShaderStrings__sv_instance = ShaderStrings__new_0()
    Return 0
    Return 0
End Function
Function ShaderStrings__initFields%(this%)
    ShaderStrings__uset_NO_PROGRAM_HANDLE(this, jr_str(jls_bc69ae9c4d32911b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderStrings__uset_UNIFORM_BLOCK_HANDLE(this, jr_str(jls_d1efeedceca30f80))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderStrings__uset_UNIFORM_HANDLE(this, jr_str(jls_22652eba7d12510d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderStrings__uset_UNIFORM_ATTRIBUTE_HANDLE(this, jr_str(jls_50c2ffe87eb9b78d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShaderStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShaderStrings__initFields(this)
    Return 0
End Function
Function ShaderStrings__new_0%()
    Local this%
    ShaderStrings__clinit()
    this = jnew(jcid_ShaderStrings, jsize_ShaderStrings)
    ShaderStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderStrings__s_getInstance_0%()
    ShaderStrings__clinit()
    Return ShaderStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_22652eba7d12510d "Uniform Handle: "
; jstr jls_50c2ffe87eb9b78d "Uniform Attribute Handle: "
; jstr jls_bc69ae9c4d32911b "No program handle"
; jstr jls_d1efeedceca30f80 "Uniform Block Handle: "

