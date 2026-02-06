package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.io.File;

/**
 * <p>[概 要] ファイル選択画面からファイル名称を受けるためのインターフェースです。</p>
 * <p>[詳 細] ファイル選択画面からファイル名称を受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
interface ISystemAlarmTestFileChooserCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISystemAlarmTestFileChooserCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] ファイル選択画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param file 選択されたファイル
     */
    void fileChooserCallBack(File file);
}

/*
 * $Log: ISystemAlarmTestFileChooserCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
