package jp.co.ntt_f.ops.client.base.control;

import java.util.Hashtable;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;


/**
 * <p>[概 要] CS 間メッセージのディスパッチャーのインターフェースです。</p>
 * <p>[詳 細] リスナーの登録及び実行を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface ICsMessageDispatcher {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICsMessageDispatcher.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] CS 間メッセージのリスナーを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener CS 間メッセージのリスナー
     */
    void addCsMessageListener(ICsMessageListener listener);


    /**
     * <p>[概 要] 登録されている全リスナーを実行します。</p>
     * <p>[詳 細] メッセージ受信時に実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    void dispatch(ICsMessage message);


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられたパラメータを格納した Hashtable
     */
    void initialize(Hashtable args);

}


/*
 * $Log: ICsMessageDispatcher.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */