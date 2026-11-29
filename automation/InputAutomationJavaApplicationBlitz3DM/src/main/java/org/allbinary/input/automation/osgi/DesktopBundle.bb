; jpackage org.allbinary.input.automation.osgi
; jclass DesktopBundle extends Object
; jfield DesktopBundle bundle
Global DesktopBundle__sinit% = 0
Global DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME% = 0
Function DesktopBundle__sget_DESKTOP_SYMBOLIC_NAME%()
    DesktopBundle__clinit()
    Return DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME
    Return 0
End Function
Function DesktopBundle__sset_DESKTOP_SYMBOLIC_NAME%(v%)
    DesktopBundle__clinit()
    DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME = v
    Return v
    Return 0
End Function
Function DesktopBundle__clinit%()
    If (DesktopBundle__sinit <> 0) Then
        Return 0
    EndIf
    DesktopBundle__sinit = 1
    Object__clinit()
    DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME = jr_str(jls_18f70ba1708184a3)
    Return 0
    Return 0
End Function
Function DesktopBundle__initFields%(this%)
    Return 0
    Return 0
End Function
Function DesktopBundle__init_0%(this%)
    Local l_bundleContext%, l_bundleArray%, l_index%, jfirst_N67271%, l_bundle%, l_symbolicName%
    Local l_textJDialog%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DesktopBundle__initFields(this)
    l_bundleContext = InputAutomationBundleActivator__s_getBundleContext_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_bundleContext <> 0) Then
        l_bundleArray = jm_getBundles_0(l_bundleContext)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N67271 = 1
        Repeat
            If (Not jfirst_N67271) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67271 = 0
            If (Not (l_index < jr_alen(l_bundleArray))) Then
                Exit
            EndIf
            l_bundle = jr_aget(l_bundleArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_symbolicName = jm_getSymbolicName_0(l_bundle)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_symbolicName, DesktopBundle__sget_DESKTOP_SYMBOLIC_NAME()) = 0) Then
                DesktopBundle__uset_bundle(this, l_bundle)
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_textJDialog = BasicTextJDialog__new_1(jr_str(jls_a973d5fac5b37c1c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setVisible_1__hZ(l_textJDialog, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DesktopBundle__new_0%()
    Local this%
    DesktopBundle__clinit()
    this = jnew(jcid_DesktopBundle, jsize_DesktopBundle)
    DesktopBundle__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DesktopBundle__m_start_0%(this%)
    jm_start_0(DesktopBundle__uget_bundle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_18f70ba1708184a3 "org.knopflerfish.bundle.desktop"
; jstr jls_a973d5fac5b37c1c "BundlContext is Null"

