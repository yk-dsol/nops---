package jp.co.ntt_f.ops.operation.rmi.supportinfoentry;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * <p>[概 要] 対応情報管理のリモートインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public interface ISupportInfoEntry extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISupportInfoEntry.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] 対応基本情報登録・変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 対応基本情報登録・変更要求パラメータオブジェクト
     * @return 対応基本情報登録・変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResSupportInfoEntryChg supportInfoEntryChg(ReqSupportInfoEntryChg req)
                                                        throws RemoteException;

    /**
     * <p>[概 要] 対応履歴情報登録・変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 対応履歴情報登録・変更要求パラメータオブジェクト
     * @return 対応履歴情報登録・変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResSupportHistoryEntryChg supportHistoryEntryChg(ReqSupportHistoryEntryChg req)
                                                        throws RemoteException;

    /**
     * <p>[概 要] 対応情報完了・削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 対応情報完了・削除要求パラメータオブジェクト
     * @return 対応情報完了・削除応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResSupportInfoEndDelete supportInfoEndDelete(ReqSupportInfoEndDelete req)
                                                        throws RemoteException;

}

/*
 * $Log: ISupportInfoEntry.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */