; jpackage org.allbinary.logic.system.loader
; jinterface SecuredNativeLibraryInterface
; jabstract SecuredNativeLibraryInterface load_0
; jabstract SecuredNativeLibraryInterface unload_0
; jabstract SecuredNativeLibraryInterface unlock_1
; jabstract SecuredNativeLibraryInterface getLibraryName_0
; jabstract SecuredNativeLibraryInterface getName_0
Global SecuredNativeLibraryInterface__sinit% = 0
Function SecuredNativeLibraryInterface__clinit%()
    If (SecuredNativeLibraryInterface__sinit <> 0) Then
        Return 0
    EndIf
    SecuredNativeLibraryInterface__sinit = 1
    Return 0
    Return 0
End Function

